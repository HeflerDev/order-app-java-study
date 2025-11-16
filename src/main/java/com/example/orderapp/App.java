package com.example.orderapp;

import com.example.orderapp.controller.OrderController;
import com.example.orderapp.model.Order;

import java.util.Arrays;

public class App {
	public static void main(String[] args) {

		OrderController controller = new OrderController();
		Order order = controller.createOrder("John Doe", Arrays.asList("Keyboard", "Mouse"));

		System.out.println("Order Created: " + order.getId());
		System.out.println("Customer: " + order.getCustomerName());
		System.out.println("Items: " + order.getItems());

		System.out.println("\nAll orders:");

		controller.listOrders().forEach(o -> System.out.println(o.getId() + " - " + o.getCustomerName()));
	}
}
