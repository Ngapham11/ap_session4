package com.ra.controller;

import com.ra.model.dto.CategoryDto;
import com.ra.model.entity.Category;
import com.ra.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    @GetMapping("")
    public List<Category> getCategory(){
        return categoryService.findAll();
    }
    @PostMapping("/add")
    public boolean addCategory(@RequestBody CategoryDto categoryDto){
        return categoryService.save(categoryDto);
    }
    @PutMapping("/edit/{id}")
    public boolean editCategory(@PathVariable long id,CategoryDto categoryDto){
        return categoryService.update(categoryDto,id);
    }
    @DeleteMapping("/delete/{id}")
    public boolean deleteCategory(@PathVariable long id){
        return categoryService.deleteById(id);
    }
}
