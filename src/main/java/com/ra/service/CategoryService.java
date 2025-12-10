package com.ra.service;

import com.ra.model.dto.CategoryDto;
import com.ra.model.entity.Category;
import com.ra.repository.CategoryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    public List<Category> findAll(){
        return categoryRepository.findAll();
    }
    public boolean save(CategoryDto categoryDto) {
      try {
          Category category = categoryRepository.save(convert(categoryDto));
          return true;
      } catch (Exception e) {
          System.err.println(e.getMessage());
          return false;
      }

    }
    public boolean deleteById(long id) {
        try {
            Category category=findById(id);
          categoryRepository.delete(category);
          return true;
        }catch (Exception e) {
            System.err.println(e.getMessage());
            return false;
        }
    }
    public Category findById(long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    public boolean update(CategoryDto categoryDto,long id) {
        try {
         Category category=convert(categoryDto);
         category.setId(id);
          categoryRepository.save(category);
          return true;
        }catch (Exception e) {
            System.err.println(e.getMessage());
            return false;
        }
    }

    public Category convert(CategoryDto categoryDto) {
        return Category.builder().description(categoryDto.getDescription())
                .name(categoryDto.getName()).build();
    }
}
