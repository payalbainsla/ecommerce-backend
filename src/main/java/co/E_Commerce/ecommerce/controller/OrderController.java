package co.E_Commerce.ecommerce.controller;


import co.E_Commerce.ecommerce.entity.Order;
import co.E_Commerce.ecommerce.entity.Product;
import co.E_Commerce.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/order")

public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping
    public List<Order> findAll(){
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order findById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @PostMapping
    public Order save(@RequestBody Order order){
        return orderService.addOrders(order);
    }

    @PutMapping("/{id}")
    public Order update(@PathVariable Long id, @RequestBody Order order){
        return orderService.updateOrder(id, order);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        orderService.deleteOrderById(id);
    }

}
