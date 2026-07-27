package org.mct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author mtalikoti
 */
@RestController
@RequestMapping("/gmail-ai")
public class GmailAiController {
    private static final Logger log = LoggerFactory.getLogger(GmailAiController.class);

    private final GmailAssistantService assistantService;

    public GmailAiController(GmailAssistantService assistantService) {
        this.assistantService = assistantService;
    }

    @PostMapping("/chat")
    public String chat(@RequestBody String message) {
        log.info("Asking the GMAIL MCP server (live search) for topic: {}", message);
        return assistantService.ask(message);
    }
}
