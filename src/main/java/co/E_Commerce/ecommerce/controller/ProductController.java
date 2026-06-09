package co.E_Commerce.ecommerce.controller;

import co.E_Commerce.ecommerce.entity.Product;
import co.E_Commerce.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
    @RequestMapping("/products")
        public  class ProductController{
        @Autowired
        private ProductService productService;

        @GetMapping
        public List<Product> findAll(){
            return productService.getAllProducts();
        }

        @GetMapping("/{id}")
        public Optional<Product> findById(@PathVariable Long id){
            return productService.getProductById(id);
        }

        @PostMapping
        public Product save(@RequestBody Product product){
            return productService.addProduct(product);
        }

        @PutMapping("/{id}")
         public Product update(@PathVariable Long id, @RequestBody Product product){
            return productService.updateProduct(id, product);
        }

        @DeleteMapping("/{id}")
        public void delete(@PathVariable Long id){
            productService.deleteProduct(id);
        }

    }


