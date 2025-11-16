package com.example.orderapp.controller;

import com.example.orderapp.model.Order;
import com.example.orderapp.service.OrderService;

import java.util.List;

public class OrderController {
  private final OrderService service = new OrderService();

  public Order createOrder(String customerName, List<String> items) {
    return service.create(customerName, items);
  }

  public List<Order> listOrders() {
    return service.list();
  }
}
