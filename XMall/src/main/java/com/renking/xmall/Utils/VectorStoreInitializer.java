package com.renking.xmall.Utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chroma.vectorstore.ChromaVectorStore;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Order(1) // 确保在其他组件之后运行
@Slf4j
public class VectorStoreInitializer implements ApplicationRunner {


    @Autowired
    private ChromaVectorStore chromaVectorStore;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        log.info("开始初始化向量存储...");

        try {
            // 检查是否已经初始化过（可选）
            // 这里可以添加检查逻辑，避免重复初始化

            Resource resource = new ClassPathResource("Xmall--RAG.txt");
            TextReader reader = new TextReader(resource);
            List<Document> documents = reader.get();
            TokenTextSplitter splitter = new TokenTextSplitter();
            List<Document> res = splitter.apply(documents);

            chromaVectorStore.add(res);
            log.info("向量存储初始化完成，共添加 {} 个文档片段", res.size());
        } catch (Exception e) {
            log.error("向量存储初始化失败", e);
            throw e;
        }
    }
}