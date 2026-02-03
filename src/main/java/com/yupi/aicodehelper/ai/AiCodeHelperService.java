package com.yupi.aicodehelper.ai;

import com.yupi.aicodehelper.ai.guardrail.SafeGuardRail;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.guardrail.InputGuardrails;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
// 输入护轨的调用方式
@InputGuardrails({SafeGuardRail.class})
public interface AiCodeHelperService {

    @SystemMessage(fromResource = "system-prompt.txt")
    String chat(String UserMessage);

    @SystemMessage(fromResource = "system-prompt.txt")
    Result<String> chatWithRag(String UserMessage);

    @SystemMessage(fromResource = "system-prompt.txt")
    Flux<String> chatStream(@MemoryId int memoryId, @UserMessage String UserMessage);
}
