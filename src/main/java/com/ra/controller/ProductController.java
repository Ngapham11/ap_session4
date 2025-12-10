package com.ra.controller;

import com.ra.model.dto.ProductDto;
import com.ra.model.entity.Product;
import com.ra.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Product")
public class ProductController {
    @Autowired
    private ProductService productService;
    @GetMapping("")
    public List<Product> Product() {
        return productService.findAll();
    }
    @PostMapping("/add")
    public boolean addProduct(@RequestBody ProductDto productDto) {
        return productService.save(productDto);
    }
    @PutMapping("/edit/{id}")
    public boolean updateProduct(@PathVariable long id,@RequestBody ProductDto productDto) {
        return productService.update(productDto,id);
    }
    @DeleteMapping("/delete/{id}")
    public boolean deleteProduct(@PathVariable long id) {
        return productService.delete(id);
    }
}
