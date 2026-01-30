package com.dailycodework.sb_demo_app.controller;
import com.dailycodework.sb_demo_app.model.Product;
import com.dailycodework.sb_demo_app.service.IProductService;
import com.dailycodework.sb_demo_app.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequiredArgsConstructor
@RestController
@RequestMapping("/products")
public class ProductController {
    private final IProductService productService;

    @GetMapping("/all")
    public List<Product> getAllProducts(String name) {
        return productService.getProducts();
    }
    @GetMapping("/{id}/Product")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }
    @PostMapping("add")
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }
    @PutMapping("/update")
    public Product updateProduct(@RequestBody Product product,@RequestParam Long id) {
        return productService.updateProduct(product,id);
    }
    @DeleteMapping("/{id}/delete")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}
