package com.RestaurantApplication.RestaurantApplication.controller;

import com.RestaurantApplication.RestaurantApplication.Service.ProductService;
import com.RestaurantApplication.RestaurantApplication.model.Product;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.findAll());
    }

    @GetMapping("/by-category")
    public ResponseEntity<List<Product>> getByCategory(@RequestParam Long categoryId) {
        return ResponseEntity.ok(productService.findProductsByCategoryId(categoryId));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> search(@RequestParam String key) {
        return ResponseEntity.ok(productService.searchProducts(key));
    }

    @PostMapping
    public ResponseEntity<Product> create(@Valid @RequestBody Product product) {
        Product saved = productService.saveProduct(product);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();

        return ResponseEntity.created(location).body(saved);
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<Product>> createBulk(@Valid @RequestBody List<Product> products) {
        return ResponseEntity.ok(productService.saveProducts(products));
    }

    @PutMapping
    public ResponseEntity<Product> update(@Valid @RequestBody Product product) {
        return ResponseEntity.ok(productService.updateProduct(product));
    }

    @PutMapping("/bulk")
    public ResponseEntity<List<Product>> updateBulk(@Valid @RequestBody List<Product> products) {
        return ResponseEntity.ok(productService.updateProducts(products));
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestParam Long id) {
        productService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/bulk")
    public ResponseEntity<Void> deleteBulk(@RequestParam List<Long> ids) {
        productService.deleteProductsById(ids);
        return ResponseEntity.noContent().build();
    }
}