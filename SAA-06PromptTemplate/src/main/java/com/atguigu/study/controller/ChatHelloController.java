package com.atguigu.study.controller;

import com.atguigu.study.record.StudentRecord;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;

import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

@RestController
public class ChatHelloController {

    @Resource(name = "deepseek")
    private ChatModel deepseekModel;
    @Resource(name = "qwen")
    private ChatModel qwenModel;
    @Resource(name = "deepseekClient")
    private ChatClient deepseekClient;
    @Resource(name = "qwenClient")
    private ChatClient qwenClient;

    @Value("classpath:prompttemplate/atguigu-template.txt")
    private org.springframework.core.io.Resource template;

    @GetMapping("/prompttemplate/dochat")
    public String doChat(@RequestParam String topic,@RequestParam String output, @RequestParam String wordCount) {
        PromptTemplate template = new PromptTemplate(
                "讲一个关于{topic}的故事，" +
                "限制{wordCount}字以内，" +
                "输出用{output}格式");
        Prompt prompt = template.create(Map.of(
                "topic", topic,
                "output", output,
                "wordCount", wordCount
        ));
        return deepseekClient.prompt(prompt).call().content();
    }

    @GetMapping("/prompttemplate/dochat2")
    public String doChat2(@RequestParam String topic,@RequestParam String output) {
        PromptTemplate promptTemplate = new PromptTemplate(template);
        Prompt prompt = promptTemplate.create(Map.of(
                "topic", topic,
                "output_format", output
        ));
        return qwenClient.prompt(prompt).call().content();
    }

    @GetMapping("/prompttemplate/dochat3")
    public String doChat3(@RequestParam String systemTopic,@RequestParam String userTopic) {
        SystemPromptTemplate systemPromptTemplate = new SystemPromptTemplate("你是一个{systemTopic}助手，只回答{systemTopic}问题");
        Message systemMessage = systemPromptTemplate.createMessage(Map.of("systemTopic", systemTopic));
        PromptTemplate promptTemplate = new PromptTemplate("解释一下{userTopic}问题");
        Message userMessage = promptTemplate.createMessage(Map.of("userTopic", userTopic));
        Prompt prompt = new Prompt(systemMessage, userMessage);
        return qwenClient.prompt(prompt).call().content();

    }

    @GetMapping("/prompttemplate/dochat4")
    public StudentRecord doChat4(@RequestParam String name,@RequestParam String email) {
        return qwenClient.prompt().user(new Consumer<ChatClient.PromptUserSpec>(){
            @Override
            public void accept(ChatClient.PromptUserSpec promptUserSpec) {
                promptUserSpec.text("请输入你的名字：{name},年龄18，邮箱{email}");
                promptUserSpec.param( "name", name);
                promptUserSpec.param( "email", email);
            }
        }).call().entity(StudentRecord.class);
    }














}
