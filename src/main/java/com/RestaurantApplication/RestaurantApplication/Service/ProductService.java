package com.RestaurantApplication.RestaurantApplication.Service;

import com.RestaurantApplication.RestaurantApplication.model.Category;
import com.RestaurantApplication.RestaurantApplication.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {

    List<Product> findProductsByCategoryId(Long categoryId);

    public Product findById(Long id);

    public List<Product> findAll();

    public List<Product> findByName(String name);

    public Product saveProduct(Product product);
    public List<Product> saveProducts(List<Product> products);

    public void deleteById(Long id);

    public void deleteByName(String name);

    public void deleteProductsById(List<Long> ids);

    public Product updateProduct(Product product);

    public List<Product> updateProducts(List<Product> products);

    public List<Product> searchProducts(String key);
}
