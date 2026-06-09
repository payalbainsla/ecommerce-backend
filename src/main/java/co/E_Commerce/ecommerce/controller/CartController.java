package co.E_Commerce.ecommerce.controller;

import co.E_Commerce.ecommerce.entity.Cart;
import co.E_Commerce.ecommerce.repository.CartRepository;
import co.E_Commerce.ecommerce.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {
    @Autowired
    CartService cartService;

    @GetMapping
    public List<Cart> findAll() {
        return cartService.getAllCart();
    }

    @GetMapping("/{id}")
    public Cart findById(@PathVariable Long id) {
        return cartService.getCartById(id);
    }
    @PostMapping
    public Cart save(@RequestBody Cart cart) {
        return cartService.addCart(cart);
    }

    @PutMapping("/{id}")
    public Cart update(@PathVariable Long id, @RequestBody Cart cart) {
        return cartService.updateCart(id, cart);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        cartService.deleteCart(id);
    }
}
