package com.example.orderapp.service;

import com.example.orderapp.model.Order;
import com.example.orderapp.repository.OrderRepository;
import com.example.orderapp.util.IdGenerator;

import java.util.List;

public class OrderService {
  private final OrderRepository repository = new OrderRepository();

  public Order create(String customerName, List<String> items) {
    String id = IdGenerator.generate();
    Order order = new Order(id, customerName, items);
    return repository.save(order);
  }

  public List<Order> list() {
    return repository.findAll();
  }
}
