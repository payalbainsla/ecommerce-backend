package co.E_Commerce.ecommerce.service;


import co.E_Commerce.ecommerce.entity.Order;
import co.E_Commerce.ecommerce.entity.Product;
import co.E_Commerce.ecommerce.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public List<Order> getAllOrders() {

        return orderRepository.findAll();
    }
    public Order getOrderById(Long Id)
    {
        return orderRepository.findById(Id).get();
    }

    public Order addOrders(Order order) {
        return orderRepository.save(order);
    }

    public Order updateOrder(Long id, Order order){
        Order existing = orderRepository.findById(id).get();
        existing.setStatus(order.getStatus());
        existing.setTotalPrice(order.getTotalPrice());
        existing.setUser(order.getUser());
        existing.setProducts(order.getProducts());
        return orderRepository.save(existing);
    }
    public void deleteOrderById(Long id) {
        orderRepository.deleteById(id);
    }
}
