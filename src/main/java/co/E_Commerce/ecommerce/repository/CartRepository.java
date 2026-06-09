package co.E_Commerce.ecommerce.repository;

import co.E_Commerce.ecommerce.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
}
