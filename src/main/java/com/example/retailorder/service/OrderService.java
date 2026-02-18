package com.example.retailorder.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.retailorder.model.Order;
import com.example.retailorder.model.OrderItem;
import com.example.retailorder.model.Product;
import com.example.retailorder.repository.OrderItemRepository;
import com.example.retailorder.repository.OrderRepository;
import com.example.retailorder.repository.ProductRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final OrderItemRepository orderItemRepo;
    private final ProductRepository productRepo;

    public OrderService(OrderRepository orderRepo,
                        OrderItemRepository orderItemRepo,
                        ProductRepository productRepo) {
        this.orderRepo = orderRepo;
        this.orderItemRepo = orderItemRepo;
        this.productRepo = productRepo;
    }

    // ✅ PLACE ORDER
    public Order placeOrder(Order order, List<OrderItem> items) {

        double total = 0;

        // Save order first
        Order savedOrder = orderRepo.save(order);

        for (OrderItem item : items) {

            Product product = productRepo.findById(
                    item.getProduct().getId()
            ).orElseThrow();

            if (product.getStockQuantity() < item.getQuantity()) {
                throw new RuntimeException("Not enough stock!");
            }

            product.setStockQuantity(
                    product.getStockQuantity() - item.getQuantity()
            );
            productRepo.save(product);

            item.setOrder(savedOrder);
            item.setPrice(product.getUnitPrice());

            total += item.getQuantity() * product.getUnitPrice();

            orderItemRepo.save(item);
        }

        savedOrder.setTotalAmount(total);
        return orderRepo.save(savedOrder);
    }
}
