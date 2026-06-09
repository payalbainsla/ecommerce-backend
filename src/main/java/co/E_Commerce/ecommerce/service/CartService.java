package co.E_Commerce.ecommerce.service;

import co.E_Commerce.ecommerce.entity.Cart;
import co.E_Commerce.ecommerce.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class CartService {
    @Autowired
    private CartRepository cartRepository;

    public List<Cart> getAllCart()
    {
        return  cartRepository.findAll();
    }
    public Cart getCartById(Long Id)
    {
        return cartRepository.findById(Id).get();
    }

    public Cart addCart(Cart cart)
    {
        return cartRepository.save(cart);
    }

    public Cart updateCart(Long id, Cart cart){
       Cart existing = cartRepository.findById(id).get();
       existing.setUser(cart.getUser());
       existing.setProducts(cart.getProducts());
       return cartRepository.save(existing);
    }
    public void deleteCart(Long id)
    {
        cartRepository.deleteById(id);
    }
}
