package com.kssasarma;

import java.util.List;

import org.springaicommunity.a2a.server.executor.DefaultAgentExecutor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.kssasarma.services.ValueEdgeTools;

import io.a2a.server.agentexecution.AgentExecutor;
import io.a2a.spec.AgentCapabilities;
import io.a2a.spec.AgentCard;
import io.a2a.spec.AgentSkill;

@SpringBootApplication
public class ValueEdgeAgentApplication {

	public static void main(String[] args) {
		SpringApplication.run(ValueEdgeAgentApplication.class, args);
	}

	@Bean
	AgentCard agentCard(@Value("${server.port:8080}") int port,
			@Value("${server.servlet.context-path:/}") String contextPath) {
		// This AgentCard is automatically exposed at /.well-known/agent-card.json
		// Other agents discover this agent's capabilities through this endpoint
		return new AgentCard.Builder().name("Value Edge Agent")
				.description("Manages ValueEdge tickets, sends email notifications, and provides auto-fix capabilities")
				.url("http://localhost:" + port + contextPath + "/").version("1.0.0")
				.capabilities(new AgentCapabilities.Builder().streaming(false).build())
				.defaultInputModes(List.of("text")).defaultOutputModes(List.of("text"))
				.skills(List.of(
						new AgentSkill.Builder().id("find_tickets").name("Find Tickets")
								.description("Find ValueEdge tickets assigned to the user for a specific date")
								.tags(List.of("tickets", "valueedge", "issues"))
								.examples(List.of("What tickets are assigned to me for today?",
										"Show my tickets for 2026-02-12"))
								.build(),
						new AgentSkill.Builder().id("send_email").name("Send Email")
								.description("Send an email notification to a user")
								.tags(List.of("email", "notification", "communication"))
								.examples(List.of("Send an email to john@example.com about ticket VE-4001")).build(),
						new AgentSkill.Builder().id("auto_fix").name("Auto Fix Bug")
								.description("Attempt to fix a bug using GitHub Copilot integration")
								.tags(List.of("autofix", "copilot", "bug"))
								.examples(List.of("Try to auto-fix ticket VE-4001")).build()))
				.protocolVersion("0.3.0").build();
	}

	@Bean
	AgentExecutor agentExecutor(ChatClient.Builder chatClientBuilder, ValueEdgeTools tools) {
		ChatClient chatClient = chatClientBuilder.clone()
				.defaultSystem("You are a value edge agent, use the tools to findTickets and sendEmails")
				.defaultTools(tools) // Register Spring AI tools
				.build();

		return new DefaultAgentExecutor(chatClient, (chat, requestContext) -> {
			String userMessage = DefaultAgentExecutor.extractTextFromMessage(requestContext.getMessage());
			return chat.prompt().user(userMessage).call().content();
		});
	}

}
