package com.example.orderapp.repository;

import com.example.orderapp.model.Order;

import java.util.*;

public class OrderRepository {
  private final Map<String, Order> storage = new HashMap<>();

  public Order save(Order order) {
    storage.put(order.getId(), order);
    return order;
  }

  public Optional<Order> findById(String id) {
    return Optional.ofNullable(storage.get(id));
  }

  public List<Order> findAll() {
    return new ArrayList<>(storage.values());
  }
}
