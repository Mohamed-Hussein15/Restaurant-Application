package com.RestaurantApplication.RestaurantApplication.Service.impl;

import com.RestaurantApplication.RestaurantApplication.Service.ProductService;
import com.RestaurantApplication.RestaurantApplication.exceptions.DuplicateRecordException;
import com.RestaurantApplication.RestaurantApplication.exceptions.EmptyValueException;
import com.RestaurantApplication.RestaurantApplication.exceptions.NotFoundException;
import com.RestaurantApplication.RestaurantApplication.model.Category;
import com.RestaurantApplication.RestaurantApplication.model.Product;
import com.RestaurantApplication.RestaurantApplication.repository.CategoryRepository;
import com.RestaurantApplication.RestaurantApplication.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository,
                              CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    // ===================== VALIDATION HELPERS =====================

    private Category validateCategory(Long categoryId) {
        if (categoryId == null) {
            throw new EmptyValueException("Category id must not be empty");
        }

        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new NotFoundException("Category not found"));
    }

    private void validateProduct(Product product) {

        if (product.getName() == null || product.getName().isBlank()) {
            throw new EmptyValueException("Product name must not be empty");
        }

        if (product.getPrice() == null || product.getPrice() <= 0) {
            throw new EmptyValueException("Product price must be greater than 0");
        }
    }

    // ===================== READ =====================

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Product findById(Long id) {
        if (id == null) {
            throw new EmptyValueException("Product id must not be null");
        }

        return productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found"));
    }

    @Override
    public List<Product> findByName(String name) {
        if (name == null || name.isBlank()) {
            throw new EmptyValueException("Product name must not be empty");
        }

        return productRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public List<Product> findProductsByCategoryId(Long categoryId) {

        validateCategory(categoryId);

        List<Product> products = productRepository.findByCategoryId(categoryId);

        if (products.isEmpty()) {
            throw new NotFoundException("No products found for this category");
        }

        return products;
    }

    @Override
    public List<Product> searchProducts(String key) {

        if (key == null || key.isBlank()) {
            throw new EmptyValueException("Search key must not be empty");
        }

        List<Product> result =
                productRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(key, key);

        if (result.isEmpty()) {
            throw new NotFoundException("Products not found");
        }

        return result;
    }

    // ===================== CREATE =====================

    @Override
    public Product saveProduct(Product product) {

        validateProduct(product);

        if (productRepository.existsByName(product.getName())) {
            throw new DuplicateRecordException("Product already exists");
        }

        Category category = validateCategory(product.getCategory().getId());
        product.setCategory(category);

        return productRepository.save(product);
    }

    @Override
    public List<Product> saveProducts(List<Product> products) {

        if (products == null || products.isEmpty()) {
            throw new EmptyValueException("Product list must not be empty");
        }

        List<Product> validated = products.stream().map(product -> {

            validateProduct(product);

            if (productRepository.existsByName(product.getName())) {
                throw new DuplicateRecordException(
                        "Product already exists: " + product.getName()
                );
            }

            Category category = validateCategory(product.getCategory().getId());
            product.setCategory(category);

            return product;

        }).toList();

        return productRepository.saveAll(validated);
    }

    // ===================== UPDATE =====================

    @Override
    public Product updateProduct(Product product) {

        if (product.getId() == null) {
            throw new EmptyValueException("Product id must not be empty");
        }

        Product existing = findById(product.getId());

        validateProduct(product);

        Optional<Product> existingByName =
                productRepository.findByNameIgnoreCase(product.getName());

        if (existingByName.isPresent() &&
                !existingByName.get().getId().equals(product.getId())) {

            throw new DuplicateRecordException("Product name already exists");
        }

        Category category = validateCategory(product.getCategory().getId());

        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setImagePath(product.getImagePath());
        existing.setDescription(product.getDescription());
        existing.setCategory(category);

        return productRepository.save(existing);
    }

    @Override
    public List<Product> updateProducts(List<Product> products) {

        if (products == null || products.isEmpty()) {
            throw new EmptyValueException("Product list must not be empty");
        }

        List<Product> updated = products.stream().map(req -> {

            if (req.getId() == null) {
                throw new EmptyValueException("Product id must not be empty");
            }

            Product existing = findById(req.getId());

            validateProduct(req);

            Optional<Product> byName =
                    productRepository.findByNameIgnoreCase(req.getName());

            if (byName.isPresent() &&
                    !byName.get().getId().equals(req.getId())) {

                throw new DuplicateRecordException(
                        "Product name already exists: " + req.getName()
                );
            }

            Category category = validateCategory(req.getCategory().getId());

            existing.setName(req.getName());
            existing.setPrice(req.getPrice());
            existing.setImagePath(req.getImagePath());
            existing.setDescription(req.getDescription());
            existing.setCategory(category);

            return existing;

        }).toList();

        return productRepository.saveAll(updated);
    }

    // ===================== DELETE =====================

    @Override
    public void deleteById(Long id) {
        Product product = findById(id);
        productRepository.delete(product);
    }

    @Override
    public void deleteByName(String name) {

        if (!productRepository.existsByName(name)) {
            throw new NotFoundException("Product not found");
        }

        productRepository.deleteByName(name);
    }

    @Override
    public void deleteProductsById(List<Long> ids) {

        List<Product> products = productRepository.findAllById(ids);

        if (products.isEmpty()) {
            throw new NotFoundException("No products found");
        }

        productRepository.deleteAll(products);
    }
}