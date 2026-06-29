package com.atguigu.study.controller;

import com.alibaba.cloud.ai.dashscope.audio.DashScopeSpeechSynthesisOptions;
import com.alibaba.cloud.ai.dashscope.audio.synthesis.SpeechSynthesisModel;
import com.alibaba.cloud.ai.dashscope.audio.synthesis.SpeechSynthesisPrompt;
import com.alibaba.cloud.ai.dashscope.audio.synthesis.SpeechSynthesisResponse;
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions;
import com.alibaba.cloud.ai.dashscope.image.DashScopeImageOptions;
import jakarta.annotation.Resource;
import org.apache.tomcat.util.http.fileupload.FileUtils;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
public class ChatHelloController {

    public static final String IMAGE_MODEL = "wanx-v1";
    public static final String SPEECH_MODEL = "sambert-zhichu-v1";
    public static final String VOICE_MODEL = "longanyang";


    @Resource
    private ImageModel imageModel;

    @Resource
    private SpeechSynthesisModel speechSynthesisModel;

    @GetMapping("/image/dochat")
    public String doChat(@RequestParam(name = "msg", defaultValue = "刺猬") String msg) {
        return imageModel.call(new ImagePrompt( msg, DashScopeImageOptions.builder().withModel(IMAGE_MODEL).build()))
                .getResult()
                .getOutput()
                .getUrl();
    }

    @GetMapping("/speech/dochat")
    public String doChatSpeech(@RequestParam(name = "msg", defaultValue = "今天的天气怎么样") String msg) {
        String filePath = "D:\\" + System.currentTimeMillis() + ".mp3";
        SpeechSynthesisResponse speechSynthesisResponse = speechSynthesisModel.call(new SpeechSynthesisPrompt( msg, DashScopeSpeechSynthesisOptions.builder().model(SPEECH_MODEL).build()));
        ByteBuffer audio = speechSynthesisResponse.getResult().getOutput().getAudio();
        try {
            FileOutputStream fos = new FileOutputStream(filePath);
            fos.write(audio.array());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return filePath;
    }


}
