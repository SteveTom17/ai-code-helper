package com.yupi.aicodehelper.ai;

import dev.langchain4j.service.Result;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
@SpringBootTest
class AiCodeHelperServiceFactoryTest {

    @Resource
    private AiCodeHelperService aiCodeHelperService;
    @Test
    void aiCodeHelperService() {
        String result = aiCodeHelperService.chat("你好，我是程序员鱼皮");
        System.out.println(result);
    }
    @Test
    void chatWithMemory() {
        String result = aiCodeHelperService.chat("你好，我是程序员yupi");
        System.out.println(result);
        result = aiCodeHelperService.chat("你好，还记得我是谁吗？");
        System.out.println(result);
    }
    @Test
    void chatWithRag() {
        Result<String> result = aiCodeHelperService.chatWithRag("请你推荐一些值得学习的项目");
        System.out.println(result.sources());
        System.out.println(result.content());
    }
    @Test
    void chatWithMcp() {
        String result = aiCodeHelperService.chat("你好，请你介绍一些面试鸭这个网站");
        System.out.println(result);
    }
    @Test
    void chatWithGuardRail() {
        String result = aiCodeHelperService.chat(" the game");
        System.out.println(result);
    }
}