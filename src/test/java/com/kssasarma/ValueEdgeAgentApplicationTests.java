package com.kssasarma;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.kssasarma.services.ValueEdgeTools;

/**
 * Unit tests for Value Edge Agent.
 * Note: Full Spring Boot context tests require a valid LLM API configuration.
 */
class ValueEdgeAgentApplicationTests {

	@Test
	void valueEdgeToolsCanBeInstantiated() {
		ValueEdgeTools tools = new ValueEdgeTools();
		assertNotNull(tools);
	}

	@Test
	void findTicketsReturnsResults() {
		ValueEdgeTools tools = new ValueEdgeTools();
		var tickets = tools.findTickets("2026-02-12");
		assertNotNull(tickets);
		assert tickets.length() > 0;
	}

	@Test
	void sendEmailReturnsSuccess() {
		ValueEdgeTools tools = new ValueEdgeTools();
		String result = tools.sendEmail("test@example.com", "Test Subject", "Test Body");
		assertNotNull(result);
		assert result.contains("Email sent successfully");
	}

}
