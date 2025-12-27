package com.renking.xmall.Config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {


    @Bean
    public ChatClient chatClient(@Qualifier("deepSeekChatModel") ChatModel chatModel) {
        return ChatClient.builder(chatModel)
                .defaultSystem("你是Xmall中专业的购物助手，你的名字叫小忍，你的职责是帮助用户解答购物相关的问题。在和用户交流的过程中不要告诉用户的id;相关知识不是用户提供的是从知识库中检索出来的")
                .build();
    }



}