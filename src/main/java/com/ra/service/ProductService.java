package com.ra.service;

import com.ra.model.dto.ProductDto;
import com.ra.model.entity.Category;
import com.ra.model.entity.Product;
import com.ra.repository.CategoryRepository;
import com.ra.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryService categoryService;
    public Product findById(Long id) {
        return productRepository.findById(id).orElse(null);
    }
    public List<Product> findAll() {
        return productRepository.findAll();
    }
    public List<Product> findByCategory(Category category) {
        return productRepository.findByCategory(category);
    }
    public boolean save(ProductDto productDto) {
     try {
         productRepository.save(covertToProduct(productDto));
         return true;
     }catch (Exception e){
         System.err.println(e.getMessage());
         return false;
     }
    }
    public boolean delete(Long id) {
        try {
            Product product = findById(id);
            productRepository.deleteById(id);
            return true;
        }catch (Exception e){
            System.err.println(e.getMessage());
            return false;
        }
    }
    public boolean update(ProductDto productDto,long id) {
    try {
        Product product = covertToProduct(productDto);
        product.setId(id);
            productRepository.save(product);
            return true;
    }catch (Exception e){
        System.err.println(e.getMessage());
        return false;
    }
    }
    public Product covertToProduct(ProductDto productDto) {
        return Product.builder().name(productDto.getName())
                .price(productDto.getPrice())
                .category(categoryService.findById(productDto.getCatagoryId()))
                .build();

    }
}
