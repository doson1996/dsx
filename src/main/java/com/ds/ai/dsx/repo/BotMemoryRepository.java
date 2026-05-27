package com.ds.ai.dsx.repo;

import com.ds.ai.dsx.domain.BotMemory;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author ds
 */
@Repository
public interface BotMemoryRepository extends MongoRepository<BotMemory, String> {

    /**
     * 根据会话id查询聊天记录
     *
     * @param conversationId
     * @return
     */
    List<BotMemory> findByConversationId(String conversationId);

    /**
     * 根据会话id删除聊天记录
     *
     * @param conversationId
     * @return
     */
    Boolean deleteByConversationId(String conversationId);

}
