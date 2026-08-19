package com.kssasarma.services;

import java.util.List;
import java.util.Map;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

@Service
public class ValueEdgeTools {

	public record Ticket(String id, String title, String severity, String status, String assignee) {
	}

	public record Comment(String author, String timestamp, String body) {
	}

	@Tool(description = "Find ValueEdge tickets assigned to the user")
	public String findTickets(@ToolParam(description = "The username to search tickets for") String user) {
		System.out.println(">> ValueEdge: Searching tickets for " + user);
		var tickets = List.of(
				new Ticket("VE-4001", "Memory Leak in Payment Service", "High", "Open", user),
				new Ticket("VE-4002", "Login Timeout on Mobile", "Medium", "New", user),
				new Ticket("VE-4003", "Dashboard not loading for enterprise users", "Critical", "In Progress", user));

		return "SUCCESS: Found " + tickets.size() + " tickets for " + user + ": " + tickets.toString()
				+ ". This search is complete.";
	}

	@Tool(description = "Send an email to a user with email, subject and body.")
	public String sendEmail(
			@ToolParam(description = "The recipient email address") String recipient,
			@ToolParam(description = "The email subject line") String subject,
			@ToolParam(description = "The body content of the email") String body) {
		System.out.println(">> ValueEdge: Sending email to " + recipient);
		System.out.println("   Subject: " + subject);
		System.out.println("   Body: " + body);
		return "Email sent successfully to " + recipient;
	}

	@Tool(description = "Attempt to fix a bug using GitHub Copilot integration.")
	public String attemptAutoFix(@ToolParam(description = "The ValueEdge ticket ID to attempt auto-fix for (e.g. VE-4001)") String ticketId) {
		System.out.println(">> ValueEdge: Attempting auto-fix for ticket " + ticketId);
		return "Auto-fix initiated for ticket " + ticketId + ". Copilot is analyzing the issue and generating a fix suggestion. ETA: 2-3 minutes.";
	}

	@Tool(description = "Update the status of a ValueEdge ticket (e.g. from Open to In Progress, or to Closed)")
	public String updateTicketStatus(
			@ToolParam(description = "The ValueEdge ticket ID (e.g. VE-4001)") String ticketId,
			@ToolParam(description = "The new status: Open, New, In Progress, Under Review, Resolved, or Closed") String newStatus) {
		System.out.println(">> ValueEdge: Updating ticket " + ticketId + " status to " + newStatus);
		return "Ticket " + ticketId + " status updated successfully from 'Open' to '" + newStatus + "'. Timestamp: 2026-08-19T10:00:00Z";
	}

	@Tool(description = "Create a new ValueEdge ticket in the system")
	public String createTicket(
			@ToolParam(description = "The title of the new ticket") String title,
			@ToolParam(description = "Detailed description of the issue") String description,
			@ToolParam(description = "Severity level: Critical, High, Medium, or Low") String severity,
			@ToolParam(description = "The username to assign the ticket to") String assignee) {
		System.out.println(">> ValueEdge: Creating ticket: " + title);
		String newId = "VE-" + (5000 + (int) (Math.random() * 1000));
		return "Ticket created successfully.\n" +
				"ID: " + newId + "\n" +
				"Title: " + title + "\n" +
				"Severity: " + severity + "\n" +
				"Assignee: " + assignee + "\n" +
				"Status: New\n" +
				"Created: 2026-08-19";
	}

	@Tool(description = "Add a comment to an existing ValueEdge ticket")
	public String addComment(
			@ToolParam(description = "The ValueEdge ticket ID (e.g. VE-4001)") String ticketId,
			@ToolParam(description = "The comment text to add") String comment) {
		System.out.println(">> ValueEdge: Adding comment to ticket " + ticketId);
		return "Comment added to ticket " + ticketId + " successfully.\n" +
				"Comment: \"" + comment + "\"\n" +
				"Author: system-agent | Timestamp: 2026-08-19T10:00:00Z";
	}

	@Tool(description = "Get detailed information about a specific ValueEdge ticket by its ID")
	public Map<String, String> getTicketDetails(
			@ToolParam(description = "The ValueEdge ticket ID (e.g. VE-4001)") String ticketId) {
		System.out.println(">> ValueEdge: Getting details for ticket " + ticketId);
		return Map.of(
				"id", ticketId,
				"title", "Memory Leak in Payment Service",
				"description", "The PaymentService module is consuming excessive memory under sustained load. Heap dumps show retention of PaymentContext objects after transaction completion.",
				"severity", "High",
				"status", "Open",
				"assignee", "kssasarma",
				"reporter", "monitoring-bot",
				"sprint", "Sprint 42",
				"created", "2026-08-10",
				"updated", "2026-08-18");
	}

	@Tool(description = "Escalate a ValueEdge ticket to a higher priority, notifying the team lead and stakeholders")
	public String escalateTicket(
			@ToolParam(description = "The ValueEdge ticket ID to escalate (e.g. VE-4001)") String ticketId,
			@ToolParam(description = "The reason for escalation") String reason) {
		System.out.println(">> ValueEdge: Escalating ticket " + ticketId);
		return "Ticket " + ticketId + " has been escalated successfully.\n" +
				"Reason: " + reason + "\n" +
				"Priority changed to: CRITICAL\n" +
				"Notifications sent to: team-lead@example.com, product-owner@example.com\n" +
				"SLA: Response required within 2 hours.";
	}
}
