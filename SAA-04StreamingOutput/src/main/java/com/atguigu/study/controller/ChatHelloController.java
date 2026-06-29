package com.atguigu.study.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class ChatHelloController {

//    @Resource(name = "deepseek")
//    private ChatModel deepseekModel;
//    @Resource(name = "qwen")
//    private ChatModel qwenModel;
//
//    @GetMapping("/deepseek/dochat")
//    public Flux<String> doChat(@RequestParam(name = "smg", defaultValue = "你是谁") String smg) {
//        return deepseekModel.stream(smg);
//    }
//
//    @GetMapping("/qwen/dochat")
//    public String doChat2(@RequestParam(name = "smg", defaultValue = "你是谁") String smg) {
//        return qwenModel.call(smg);
//    }

    @Resource(name = "deepseekClient")
    private ChatClient deepseekClient;
    @Resource(name = "qwenClient")
    private ChatClient qwenClient;

    @GetMapping("/deepseek/dochat")
    public Flux<String> doChat(@RequestParam(name = "smg", defaultValue = "你是谁") String smg) {
        return deepseekClient.prompt().system("你的名字是团团").user(smg).stream().content();
    }

    @GetMapping("/qwen/dochat")
    public String doChat2(@RequestParam(name = "smg", defaultValue = "你是谁") String smg) {
        return qwenClient.prompt().user(smg).call().content();
    }
































}
