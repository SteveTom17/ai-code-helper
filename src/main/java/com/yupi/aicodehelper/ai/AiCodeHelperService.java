package com.yupi.aicodehelper.ai;

import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;
import org.springframework.stereotype.Service;

@Service
public interface AiCodeHelperService {

    @SystemMessage(fromResource = "system-prompt.txt")
    String chat(String UserMessage);

    @SystemMessage(fromResource = "system-prompt.txt")
    Result<String> chatWithRag(String UserMessage);
}
