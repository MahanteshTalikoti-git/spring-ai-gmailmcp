package org.mct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * @author mtalikoti
 */
@Component
public class McpToolPrinter implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(McpToolPrinter.class);

    private final ToolCallbackProvider provider;

    public McpToolPrinter(ToolCallbackProvider provider) {
        this.provider = provider;
    }

    @Override
    public void run(String... args) {
        log.info("McpToolPrinter.run method {}", args);
        Arrays.stream(provider.getToolCallbacks()).toList()
                    .forEach(tool ->
                            System.out.println(
                                    tool.getToolDefinition().name()));
    }
}
