package com.renking.xmall.Service;

import com.renking.xmall.Entity.SessionHistory;
import org.springframework.ai.chat.messages.Message;
import reactor.core.publisher.Flux;

import java.util.List;

public interface DeepSeekService {
    List<Message> getChatHistoryBySessionIdAndUserId(String sessionId,Integer userId);

    Boolean saveHistory(SessionHistory sessionHistory);

    List<SessionHistory> getChatContentBySessionIdAndUserId(String sessionId, Integer userId);
}
