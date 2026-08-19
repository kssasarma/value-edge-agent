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
		return new AgentCard.Builder()
				.name("Value Edge Agent")
				.description("Manages ValueEdge tickets: finding, creating, updating, escalating tickets, adding comments, getting ticket details, sending email notifications, and auto-fixing bugs")
				.url("http://localhost:" + port + contextPath + "/")
				.version("1.0.0")
				.capabilities(new AgentCapabilities.Builder().streaming(false).build())
				.defaultInputModes(List.of("text"))
				.defaultOutputModes(List.of("text"))
				.skills(List.of(
						new AgentSkill.Builder()
								.id("find_tickets")
								.name("Find Tickets")
								.description("Find all ValueEdge tickets assigned to a specific user")
								.tags(List.of("tickets", "valueedge", "issues", "search"))
								.examples(List.of("What tickets are assigned to me?", "Show tickets for kssasarma"))
								.build(),
						new AgentSkill.Builder()
								.id("send_email")
								.name("Send Email")
								.description("Send an email notification to a user about a ticket or any subject")
								.tags(List.of("email", "notification", "communication"))
								.examples(List.of("Send an email to john@example.com about ticket VE-4001"))
								.build(),
						new AgentSkill.Builder()
								.id("auto_fix")
								.name("Auto Fix Bug")
								.description("Attempt to auto-fix a bug using GitHub Copilot integration for a given ticket ID")
								.tags(List.of("autofix", "copilot", "bug", "fix"))
								.examples(List.of("Try to auto-fix ticket VE-4001", "Use Copilot to fix VE-4002"))
								.build(),
						new AgentSkill.Builder()
								.id("update_ticket_status")
								.name("Update Ticket Status")
								.description("Update the status of a ValueEdge ticket (Open, In Progress, Under Review, Resolved, Closed)")
								.tags(List.of("update", "status", "ticket", "valueedge"))
								.examples(List.of("Mark VE-4001 as In Progress", "Close ticket VE-4002", "Set VE-4003 to Under Review"))
								.build(),
						new AgentSkill.Builder()
								.id("create_ticket")
								.name("Create Ticket")
								.description("Create a new ValueEdge ticket with title, description, severity, and assignee")
								.tags(List.of("create", "ticket", "valueedge", "new"))
								.examples(List.of("Create a High severity ticket for login failures assigned to alice", "Open a new ValueEdge ticket for the payment bug"))
								.build(),
						new AgentSkill.Builder()
								.id("add_comment")
								.name("Add Comment")
								.description("Add a comment to an existing ValueEdge ticket")
								.tags(List.of("comment", "ticket", "valueedge", "note"))
								.examples(List.of("Add a comment to VE-4001 saying the fix is deployed", "Comment on VE-4002 that we need more details"))
								.build(),
						new AgentSkill.Builder()
								.id("get_ticket_details")
								.name("Get Ticket Details")
								.description("Retrieve full details of a specific ValueEdge ticket including description, severity, assignee, and history")
								.tags(List.of("ticket", "details", "valueedge", "info"))
								.examples(List.of("Show me the details of VE-4001", "What is ticket VE-4002 about?"))
								.build(),
						new AgentSkill.Builder()
								.id("escalate_ticket")
								.name("Escalate Ticket")
								.description("Escalate a ValueEdge ticket to critical priority with notifications to team lead and stakeholders")
								.tags(List.of("escalate", "priority", "ticket", "critical", "urgent"))
								.examples(List.of("Escalate VE-4001 because the payment service is down in production", "Mark VE-4003 as critical and notify stakeholders"))
								.build()))
				.protocolVersion("0.3.0")
				.build();
	}

	@Bean
	AgentExecutor agentExecutor(ChatClient.Builder chatClientBuilder, ValueEdgeTools tools) {
		ChatClient chatClient = chatClientBuilder.clone()
				.defaultSystem("""
						You are a ValueEdge specialist agent. Use your tools to manage tickets and communications.
						Available tools and when to use them:
						- findTickets: when asked to list or find tickets assigned to a user
						- sendEmail: when asked to send an email or notification
						- attemptAutoFix: when asked to auto-fix or use Copilot to fix a bug in a ticket
						- updateTicketStatus: when asked to change a ticket's status (e.g. mark as In Progress, close a ticket)
						- createTicket: when asked to open or create a new ticket
						- addComment: when asked to add a note or comment to a ticket
						- getTicketDetails: when asked for the full details of a specific ticket
						- escalateTicket: when asked to escalate, raise priority, or mark a ticket as urgent/critical
						Always use tools when you can. Provide clear, concise responses from tool results.
						""")
				.defaultTools(tools)
				.build();

		return new DefaultAgentExecutor(chatClient, (chat, requestContext) -> {
			String userMessage = DefaultAgentExecutor.extractTextFromMessage(requestContext.getMessage());
			return chat.prompt().user(userMessage).call().content();
		});
	}

}
