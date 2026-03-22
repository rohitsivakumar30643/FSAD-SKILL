package com.example.skill8.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.skill8.model.Product;
import com.example.skill8.repository.ProductRepository;
@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    ProductRepository repo;
    @PostMapping
    public Product addProduct(@RequestBody Product product){
        return repo.save(product);
    }
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category){
        return repo.findByCategory(category);
    }
    @GetMapping("/filter")
    public List<Product> filterByPrice(@RequestParam double min,@RequestParam double max){
        return repo.findByPriceBetween(min,max);
    }
    @GetMapping("/sorted")
    public List<Product> getSortedProducts(){
        return repo.getProductsSortedByPrice();
    }
    @GetMapping("/expensive/{price}")
    public List<Product> getExpensive(@PathVariable double price){
        return repo.getExpensiveProducts(price);
    }
}