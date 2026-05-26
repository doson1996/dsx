package com.ds.ai.dsx.model;

import java.util.concurrent.ConcurrentHashMap;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions;
import com.alibaba.cloud.ai.dashscope.common.DashScopeApiConstants;
import com.alibaba.cloud.ai.dashscope.spec.DashScopeApiSpec;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.observation.ChatModelObservationContext;
import org.springframework.ai.chat.observation.ChatModelObservationDocumentation;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.model.ModelOptionsUtils;
import org.springframework.ai.model.tool.ToolCallingChatOptions;
import org.springframework.ai.model.tool.ToolExecutionResult;
import org.springframework.http.ResponseEntity;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;
import reactor.core.publisher.Flux;

/**
 * @author ds
 * @date 2026/5/25
 * @description
 */
public class LLMChatModel implements ChatModel {

    @Override
    public ChatResponse call(Prompt prompt) {
        Assert.notNull(prompt, "Prompt must not be null");
        Assert.isTrue(!CollectionUtils.isEmpty(prompt.getInstructions()), "Prompt messages must not be empty");
        Prompt requestPrompt = this.buildRequestPrompt(prompt);
        return this.internalCall(requestPrompt, (ChatResponse)null);
    }

    public ChatResponse internalCall(Prompt prompt, ChatResponse previousChatResponse) {
        DashScopeApiSpec.ChatCompletionRequest request = this.createRequest(prompt, false);
        ChatModelObservationContext observationContext = ChatModelObservationContext.builder().prompt(prompt).provider(DashScopeApiConstants.PROVIDER_NAME).build();
        ChatResponse response = (ChatResponse) ChatModelObservationDocumentation.CHAT_MODEL_OPERATION.observation(this.observationConvention, DEFAULT_OBSERVATION_CONVENTION, () -> observationContext, this.observationRegistry).observe(() -> {
            ResponseEntity<DashScopeApiSpec.ChatCompletion> completionEntity = (ResponseEntity)this.retryTemplate.execute((ctx) -> this.dashscopeApi.chatCompletionEntity(request, this.getAdditionalHttpHeaders(prompt)));
            DashScopeApiSpec.ChatCompletion completionResponse = (DashScopeApiSpec.ChatCompletion)completionEntity.getBody();
            ChatResponse chatResponse = this.toChatResponse(completionResponse, previousChatResponse, request, (ConcurrentHashMap)null);
            observationContext.setResponse(chatResponse);
            return chatResponse;
        });
        if (this.toolExecutionEligibilityPredicate.isToolExecutionRequired(prompt.getOptions(), response)) {
            ToolExecutionResult toolExecutionResult = this.toolCallingManager.executeToolCalls(prompt, response);
            return toolExecutionResult.returnDirect() ? ChatResponse.builder().from(response).generations(ToolExecutionResult.buildGenerations(toolExecutionResult)).build() : this.internalCall(new Prompt(toolExecutionResult.conversationHistory(), prompt.getOptions()), response);
        } else {
            return response;
        }
    }

    Prompt buildRequestPrompt(Prompt prompt) {
        DashScopeChatOptions runtimeOptions = null;
        if (prompt.getOptions() != null) {
            ChatOptions var4 = prompt.getOptions();
            if (var4 instanceof ToolCallingChatOptions) {
                ToolCallingChatOptions toolCallingChatOptions = (ToolCallingChatOptions)var4;
                runtimeOptions = (DashScopeChatOptions) ModelOptionsUtils.copyToTarget(toolCallingChatOptions, ToolCallingChatOptions.class, DashScopeChatOptions.class);
            } else {
                runtimeOptions = (DashScopeChatOptions)ModelOptionsUtils.copyToTarget(prompt.getOptions(), ChatOptions.class, DashScopeChatOptions.class);
            }
        }

        DashScopeChatOptions requestOptions = (DashScopeChatOptions)ModelOptionsUtils.merge(runtimeOptions, this.defaultOptions, DashScopeChatOptions.class);
        if (runtimeOptions != null && !CollectionUtils.isEmpty(runtimeOptions.getHttpHeaders())) {
            requestOptions.setHttpHeaders(runtimeOptions.getHttpHeaders());
        } else {
            requestOptions.setHttpHeaders(this.defaultOptions.getHttpHeaders());
        }

        if (runtimeOptions != null) {
            requestOptions.setInternalToolExecutionEnabled((Boolean)ModelOptionsUtils.mergeOption(runtimeOptions.getInternalToolExecutionEnabled(), this.defaultOptions.getInternalToolExecutionEnabled()));
            requestOptions.setToolNames(ToolCallingChatOptions.mergeToolNames(runtimeOptions.getToolNames(), this.defaultOptions.getToolNames()));
            requestOptions.setToolCallbacks(ToolCallingChatOptions.mergeToolCallbacks(runtimeOptions.getToolCallbacks(), this.defaultOptions.getToolCallbacks()));
            requestOptions.setToolContext(ToolCallingChatOptions.mergeToolContext(runtimeOptions.getToolContext(), this.defaultOptions.getToolContext()));
            requestOptions.setExtraBody(this.mergeExtraBody(runtimeOptions.getExtraBody(), this.defaultOptions.getExtraBody()));
        } else {
            requestOptions.setInternalToolExecutionEnabled(this.defaultOptions.getInternalToolExecutionEnabled());
            requestOptions.setToolNames(this.defaultOptions.getToolNames());
            requestOptions.setToolCallbacks(this.defaultOptions.getToolCallbacks());
            requestOptions.setToolContext(this.defaultOptions.getToolContext());
            requestOptions.setExtraBody(this.defaultOptions.getExtraBody());
        }

        ToolCallingChatOptions.validateToolCallbacks(requestOptions.getToolCallbacks());
        return new Prompt(prompt.getInstructions(), requestOptions);
    }

    @Override
    public ChatOptions getDefaultOptions() {
        return ChatModel.super.getDefaultOptions();
    }

    @Override
    public Flux<ChatResponse> stream(Prompt prompt) {
        return ChatModel.super.stream(prompt);
    }
}
