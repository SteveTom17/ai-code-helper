package com.yupi.aicodehelper.ai;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AiCodeHelperTest {
    @Resource
    private AiCodeHelper aiCodeHelper;
    @Test
    void testAiCodeHelper() {
        aiCodeHelper.chat("你好，我是一个程序员");
    }
}