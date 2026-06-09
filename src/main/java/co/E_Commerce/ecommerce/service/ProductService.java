package co.E_Commerce.ecommerce.service;

import co.E_Commerce.ecommerce.entity.Product;
import co.E_Commerce.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

   public List<Product> getAllProducts(){

       return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id){
       return productRepository.findById(id);
    }

    public Product addProduct(Product product){
      return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product product){
       Product existing = productRepository.findById(id).get();
       existing.setName(product.getName());
       existing.setPrice(product.getPrice());
       existing.setStock(product.getStock());
       existing.setCategory(product.getCategory());
       return productRepository.save(existing);
    }

    public void deleteProduct(Long id){
       productRepository.deleteById(id);
    }
}
