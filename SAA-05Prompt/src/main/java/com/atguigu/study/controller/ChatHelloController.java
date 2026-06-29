package com.atguigu.study.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.ToolResponseMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
public class ChatHelloController {

    @Resource(name = "deepseek")
    private ChatModel deepseekModel;
    @Resource(name = "qwen")
    private ChatModel qwenModel;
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

    @GetMapping("/prompt/dochat")
    public Flux<String> doChat(@RequestParam(name = "smg", defaultValue = "你是谁") String smg) {
        return deepseekClient.prompt().system("你是一个法律助手，只回答法律问题，其余的问题告诉他无可奉告。").user(smg).stream().content();
    }

    @GetMapping("/qwen/dochat")
    public String doChat2(@RequestParam(name = "smg", defaultValue = "你是谁") String smg) {
        return qwenClient.prompt().user(smg).call().content();
    }

    @GetMapping("/prompt/dochat3")
    public Flux<String> doChat3(@RequestParam(name = "smg", defaultValue = "你是谁") String smg){
        //系统小时
        SystemMessage systemMessage = new SystemMessage("你是一个讲故事的助手，每次故事在300字内");
        //用户消息
        UserMessage  userMessage = new UserMessage(smg);
        Prompt prompt = new Prompt(systemMessage, userMessage);
//        return qwenClient.prompt(prompt).call().content();
        return deepseekModel.stream(prompt).map(e->e.getResults().get(0).getOutput().getText());
    }
    @GetMapping("/prompt/dochat4")
    public Flux<ChatResponse> doChat4(@RequestParam(name = "smg", defaultValue = "你是谁") String smg){
        //系统小时
        SystemMessage systemMessage = new SystemMessage("你是一个讲故事的助手，每次故事在300字内");
        //用户消息
        UserMessage  userMessage = new UserMessage(smg);
        Prompt prompt = new Prompt(systemMessage, userMessage);
//        return qwenClient.prompt(prompt).call().content();
        return deepseekModel.stream(prompt);
    }

    @GetMapping("/prompt/dochat5")
    public String doChat5(@RequestParam(name = "smg", defaultValue = "你是谁") String smg){
        AssistantMessage assistantMessage = deepseekClient.prompt()
                .user(smg)
                .call()
                .chatResponse()
                .getResult()
                .getOutput();
        return assistantMessage.getText();
    }

    //天气
    @GetMapping("/prompt/dochat6")
    public String doChat6(@RequestParam(name = "smg", defaultValue = "杭州") String smg){
        String answer = qwenClient.prompt()
                .system("你是一个天气查询助手")
                .user("请查询"+smg+"天气,未来三天的天气情况如何")
                .call()
                .chatResponse()
                .getResult()
                .getOutput()
                .getText();
        ToolResponseMessage toolResponseMessage = new ToolResponseMessage(
                List.of(new ToolResponseMessage.ToolResponse("1", "获得天气", smg))
        );
        String toolResponse = toolResponseMessage.getText();
        return answer + toolResponse;

    }































}
