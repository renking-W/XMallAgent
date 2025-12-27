package com.renking.xmall.Service.Impl;

import com.renking.xmall.Entity.SessionHistory;
import com.renking.xmall.Mapper.SessionHistoryMapper;
import com.renking.xmall.Service.DeepSeekService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class DeepSeekServiceImpl implements DeepSeekService {


    private final SessionHistoryMapper sessionHistoryMapper;

    @Override
    public List<Message> getChatHistoryBySessionIdAndUserId(String sessionId,Integer userId) {

        List<SessionHistory> res = sessionHistoryMapper.selectHistoriesBySessionIdAndUserId(sessionId,userId);

        return res.stream().map(history -> {
            if(history.getRole().equals("user")){
                return new UserMessage(history.getContent());
            }else{
                return new AssistantMessage(history.getContent());
            }
        }).collect(Collectors.toList());
    }

    @Override
    public Boolean saveHistory(SessionHistory sessionHistory) {
        return sessionHistoryMapper.insertSessionHistory(sessionHistory);
    }

    @Override
    public List<SessionHistory> getChatContentBySessionIdAndUserId(String sessionId, Integer userId) {
        return sessionHistoryMapper.selectHistoriesBySessionIdAndUserId(sessionId,userId);
    }
}
