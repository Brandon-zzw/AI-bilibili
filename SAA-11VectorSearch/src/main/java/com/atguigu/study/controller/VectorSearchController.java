package com.atguigu.study.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class VectorSearchController {

    @Resource
    private VectorStore vectorStore;

    @Resource
    @Qualifier("qwenChatClient")
    private ChatClient chatClient;

    /**
     * RAG 对话接口：向量嵌入 → 相似度搜索 → 结合上下文让 LLM 回答
     *
     * @param msg 用户输入的问题，默认值"测试"
     * @return LLM 基于检索到的参考资料生成的回答
     */
    @GetMapping("/test/chat")
    public String chat(@RequestParam(name = "msg", defaultValue = "测试") String msg) {
        // 1. 在 VectorStore 中进行相似度搜索
        List<Document> docs = vectorStore.similaritySearch(
                SearchRequest.builder().query(msg).topK(3).build()
        );

        // 2. 拼接搜索结果作为上下文
        String context = docs.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n"));

        // 3. 将上下文 + 用户问题交给 ChatClient 回答
        return chatClient.prompt()
                .system("请根据以下参考资料回答用户问题，如果资料中没有相关内容，请说明。\n参考资料：\n" + context)
                .user(msg)
                .call()
                .content();
    }
}
