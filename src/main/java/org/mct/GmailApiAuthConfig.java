package org.mct;

import io.modelcontextprotocol.client.transport.HttpClientStreamableHttpTransport;
import io.modelcontextprotocol.client.transport.customizer.McpSyncHttpClientRequestCustomizer;
import org.springframework.ai.mcp.customizer.McpClientCustomizer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;

/**
 * @author mtalikoti
 */
@Configuration
public class GmailApiAuthConfig {
    @Bean
    McpClientCustomizer<HttpClientStreamableHttpTransport.Builder> xApiBearerAuth(@Value("${GMAIL_BEARER_TOKEN:}") String token) {
        McpSyncHttpClientRequestCustomizer addBearer = (request, method, uri, endpoint, context) -> {
            if (StringUtils.hasText(token) && "gmailmcp.googleapis.com".equals(uri.getHost())) {
                request.header("Authorization", "Bearer " + token);
            }
        };
        return (name, builder) -> builder.httpRequestCustomizer(addBearer);
    }
}
