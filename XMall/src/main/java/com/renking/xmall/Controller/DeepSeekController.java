package com.renking.xmall.Controller;

import com.renking.xmall.Entity.Result;
import com.renking.xmall.Entity.SessionHistory;
import com.renking.xmall.Service.DeepSeekService;
import com.renking.xmall.Utils.AiToolsUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chroma.vectorstore.ChromaVectorStore;
import org.springframework.ai.document.Document;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/deepseek")
@RequiredArgsConstructor
@Slf4j
public class DeepSeekController {

    private final ChatClient chatClient;
    private final DeepSeekService deepSeekService;
    private final AiToolsUtil aiToolsUtil;
    private final ChromaVectorStore chromaVectorStore;


    //前端传参： message,sessionId
    @GetMapping(value = "/chat",produces = "text/html;charset=UTF-8")
    public Flux<String> chat(@RequestParam("message") String message,@RequestParam("sessionId") String sessionId,@RequestParam("userId") Integer userId) {
        log.info("用户输入：{}", message);
        //先请求向量数据库 ChromaVector
        List<Document> documents = chromaVectorStore.similaritySearch(message);
        String context = "";
        if(documents.size()==0){
            context = "知识库中没有找到相关知识,自行判断是否调用tools";
        }else{
            context = "已经找到如下相关知识：\n\n";
            for (Document document : documents) {
                context = context + document.getText() + "\n\n";
            }
        }
        message = "相关知识：" + context+"\n\n用户问题：" + message + "\n我的用户id是"+userId;
        Flux<String> flux;
        List<Message> histories = deepSeekService.getChatHistoryBySessionIdAndUserId(sessionId,userId).stream().limit(10).collect(Collectors.toList());
        flux = chatClient.prompt()
                .messages(histories)
                .user(message)
                .tools(aiToolsUtil)
                .stream().content();
        log.info("AI输出：{}", flux);
        return flux;
//        return deepSeekService.saveHistory(sessionId, message, flux, userId);
    }

    /**
     * 获取聊天内容
     * @param sessionId
     * @param userId
     * @return
     */
    @GetMapping("/chatContent")
    public Result<List<SessionHistory>> chatContent(@RequestParam("sessionId") String sessionId,@RequestParam("userId") Integer userId) {
        List<SessionHistory> history = deepSeekService.getChatContentBySessionIdAndUserId(sessionId, userId);
        return Result.success(history);
    }

    @PostMapping("/save")
    public Result<String> saveChatHistory(@RequestBody SessionHistory sessionHistory) {
        if(deepSeekService.saveHistory(sessionHistory)){
            return Result.success("保存成功");
        }else{
            return Result.failure(500,"保存失败");
        }
    }



}
