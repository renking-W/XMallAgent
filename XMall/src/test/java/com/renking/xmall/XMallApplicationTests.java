package com.renking.xmall;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import com.renking.xmall.Config.RedisConfig;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chroma.vectorstore.ChromaVectorStore;
import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.List;
import java.util.concurrent.TimeUnit;
import org.springframework.ai.reader.TextReader;


@SpringBootTest
class XMallApplicationTests {


    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    @Autowired
    private ChromaVectorStore chromaVectorStore;
    @Autowired
    private DashScopeChatModel dashScopeChatModel;




    @Test
    void contextLoads() {
        String phone = "18888888888";
        String token = "token";
        stringRedisTemplate.opsForValue().set(RedisConfig.USER_TOKEN_KEY+":"+phone, token, 60*60*8L, TimeUnit.SECONDS);
    }

    @Test
    void buildVectorStore(){
        Resource resource = new ClassPathResource("Xmall--RAG.txt");
        TextReader reader = new TextReader(resource);
        List<Document> documents = reader.get();
        TokenTextSplitter splitter = new TokenTextSplitter();
        List<Document> res = splitter.apply(documents);
//        res.forEach(d -> {
//            System.out.println(d.getText());
//        });
        chromaVectorStore.add(res);
        queryVectorStore();
    }

    @Test
    void queryVectorStore() {
        // 使用相似性搜索查询
        SearchRequest searchRequest = SearchRequest.builder()
                .query("为什么购买商品失败了我的用户id是10")
                .similarityThreshold(0.5)
                .build();
        List<Document> results = chromaVectorStore.similaritySearch(searchRequest);
        System.out.println("找到 " + results.size() + " 个相关文档:");
        results.forEach(doc -> System.out.println(doc.getText()));
    }

    public static void main (String[] args) {
        System.out.println(System.getenv("DEEPSEEK_APIKEY"));
    }


}
