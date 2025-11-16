package com.example.orderapp.model;

import java.time.LocalDateTime;
import java.util.List;

public class Order {
	private String id;
	private String customerName;
	private List<String> items;
	private LocalDateTime createdAt;

	public Order(String id, String customerName, List<String> items) {
		this.id = id;
		this.customerName = customerName;
		this.items = items;
		this.createdAt = LocalDateTime.now();
	}

	public String getId() {
		return id;
	}

	public String getCustomerName() {
		return customerName;
	}

	public List<String> getItems() {
		return items;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

}
