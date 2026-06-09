package co.E_Commerce.ecommerce.repository;

import co.E_Commerce.ecommerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
