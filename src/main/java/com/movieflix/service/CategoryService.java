package com.movieflix.service;

import com.movieflix.entity.Category;
import com.movieflix.exception.ExistingNameOrEmailException;
import com.movieflix.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public void verifyName(String name){
        Optional<Category> byName = categoryRepository.findByName(name);
        if (byName.isPresent()){
            throw new ExistingNameOrEmailException("Essa categoria já foi criada");
        }
    }

    public Category saveCategory(Category category){
        this.verifyName(category.getName());
        return categoryRepository.save(category);
    }

    public List<Category> findAllCategory(){
        return categoryRepository.findAll();
    }

    public Optional<Category> findCategoryById(Long id){
        return categoryRepository.findById(id);
    }

    public Optional<Category> updateCategory(Long id, Category category){
        Optional<Category> categoryById = this.findCategoryById(id);
        if (categoryById.isPresent()){
            Category updateCategory = categoryById.get();
            this.verifyName(category.getName());
            updateCategory.setName(category.getName());
            categoryRepository.save(updateCategory);
            return Optional.of(updateCategory);
        }
        return Optional.empty();
    }

    public void deleteCategory(Long id){
        categoryRepository.deleteById(id);
    }

}
