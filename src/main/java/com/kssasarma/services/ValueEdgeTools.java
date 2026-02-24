package com.kssasarma.services;

import java.util.List;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class ValueEdgeTools {

	public record Ticket(String id, String title, String severity, String status) {
	}

	@Tool(description = "Find ValueEdge tickets assigned to the user")
	public String findTickets(String user) {
		System.out.println(">> ValueEdge: Searching tickets for " + user);
		// Mocking data as requested. In production, use RestClient to call ValueEdge
		// API.
		var tickets = List.of(new Ticket("VE-4001", "Memory Leak in Payment Service", "High", "Open"),
				new Ticket("VE-4002", "Login Timeout on Mobile", "Medium", "New"));

		// Convert to a descriptive string
		return "SUCCESS: Found " + tickets.size() + " tickets for " + user + ": " + tickets.toString()
				+ ". This search is complete.";
	}

	@Tool(description = "Send an email to a user with email, subject and body.")
	public String sendEmail(String recipient, String subject, String body) {
		System.out.println(">> ValueEdge: Sending email to " + recipient);
		System.out.println("   Subject: " + subject);
		System.out.println("   Body: " + body);
		return "Email sent successfully to " + recipient;
	}

	// Future placeholder for Copilot integration
	@Tool(description = "Attempt to fix a bug using GitHub Copilot integration.")
	public String attemptAutoFix(String ticketId) {
		return "Auto-fix feature pending Copilot API integration for ticket: " + ticketId;
	}
}
