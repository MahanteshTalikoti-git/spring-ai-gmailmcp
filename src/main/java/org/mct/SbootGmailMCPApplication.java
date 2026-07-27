package org.mct;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootVersion;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SbootGmailMCPApplication {

	public static void main(String[] args) {
		SpringApplication.run(SbootGmailMCPApplication.class, args);
	}
	/**
	@Bean
	ChatClient chatClient(ChatClient.Builder builder){
		return builder.build();
	}**/

	// ToolCallbackProvider - will allow access to tools available via the respective MCP server
	// If you want Claude to automatically decide when to invoke Gmail tools:
	@Bean
	ChatClient chatClient(ChatClient.Builder builder, ToolCallbackProvider tools){
		return builder.defaultTools(tools).build();
	}

	@Bean
	CommandLineRunner runner() {
		return args -> {
			String springBootVersion = SpringBootVersion.getVersion();
			String springAiVersion = ChatModel.class.getPackage().getImplementationVersion();

			System.out.println("Spring Boot Version: " + springBootVersion);
			System.out.println("Spring AI Version: " + springAiVersion);
		};
	}

}
