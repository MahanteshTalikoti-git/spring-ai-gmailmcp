package org.mct;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

/**
 * @author mtalikoti
 */
@Service
public class GmailAssistantService {
    private final ChatClient chatClient;
    private final ToolCallbackProvider toolCallbackProvider;

    public GmailAssistantService(
        ChatClient chatClient,
        ToolCallbackProvider toolCallbackProvider) {
        this.chatClient = chatClient;
        this.toolCallbackProvider = toolCallbackProvider;
    }

    public String ask(String prompt) {
        return chatClient.prompt()
                .user(prompt)
                .tools(toolCallbackProvider)
                .call()
                .content();
    }
}
