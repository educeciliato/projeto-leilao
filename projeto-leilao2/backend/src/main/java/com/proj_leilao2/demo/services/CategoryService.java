package com.proj_leilao2.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proj_leilao2.demo.entities.Category;
import com.proj_leilao2.demo.repositories.CategoryRepository;

import java.util.List;

@Service
@Transactional
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public Category createCategory(Category category) {
        if (categoryRepository.existsByName(category.getName())) {
            throw new RuntimeException("Categoria com esse nome já existe");
        }
        return categoryRepository.save(category);
    }

    public Category updateCategory(Long id, Category updatedCategory) {
        Category category = findById(id);

        // Verificar se o novo nome já existe (se foi alterado)
        if (!category.getName().equals(updatedCategory.getName()) &&
                categoryRepository.existsByName(updatedCategory.getName())) {
            throw new RuntimeException("Categoria com esse nome já existe");
        }

        category.setName(updatedCategory.getName());
        category.setDescription(updatedCategory.getDescription());
        return categoryRepository.save(category);
    }

    public Category findById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
    }

    public Category findByName(String name) {
        return categoryRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
    }

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public List<Category> findActiveCategories() {
        return categoryRepository.findByIsActiveTrue();
    }

    public void deactivateCategory(Long id) {
        Category category = findById(id);
        category.setIsActive(false);
        categoryRepository.save(category);
    }

    public void activateCategory(Long id) {
        Category category = findById(id);
        category.setIsActive(true);
        categoryRepository.save(category);
    }

    public boolean existsByName(String name) {
        return categoryRepository.existsByName(name);
    }
}