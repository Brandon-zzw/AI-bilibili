package com.atguigu.study.controller;

import com.alibaba.cloud.ai.dashscope.api.DashScopeApi;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class ChatHelloController {

    @Resource
    private ChatModel chatModel;

    @GetMapping("/hello/dochat")
    public String doChat(@RequestParam(name = "smg", defaultValue = "你是谁") String smg) {
        return chatModel.call(smg);
    }

    @GetMapping("/hello/streamchat")
    public Flux<String> streamchat(@RequestParam(name = "smg", defaultValue = "你是谁") String smg) {
        return chatModel.stream(smg);
    }
























}
