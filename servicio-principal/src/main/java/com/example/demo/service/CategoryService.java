package com.example.demo.service;

import com.example.demo.dto.CategoryRequest;
import com.example.demo.dto.CategoryResponse;
import com.example.demo.dto.ProductResponse;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Category;
import com.example.demo.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository repo;
    private final ProductService productService;

    public CategoryService(CategoryRepository repo, ProductService productService) {
        this.repo = repo;
        this.productService = productService;
    }


    public List<Category> findAll(){
        return repo.findAll();
    }

    public Category findById(Long id){
        Category category=repo.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("No se encontro :c , con el id:"+id)
        );
        return category;
    }

    public Category save(Category category){
        return repo.save(category);
    }

    public Category update(Category update,Long id){
        Category category=repo.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("No se encontro :c , con el id:"+id)
        );
        category.setCategory(update.getCategory());
        return repo.save(category);
    }

    public Category toEntity(CategoryRequest req){
        Category cate= new Category();
        cate.setCategory(req.category());
        return cate;
    }

    public CategoryResponse toResponse(Category cate) {
        List<ProductResponse> products = cate.getProducts() == null
                ? List.of()
                : cate.getProducts().stream()
                  .map(productService::toResponse)
                  .toList();

        return new CategoryResponse(cate.getId(), cate.getCategory(), products);
    }
}

