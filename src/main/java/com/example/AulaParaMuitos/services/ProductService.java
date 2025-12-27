package com.example.AulaParaMuitos.services;

import com.example.AulaParaMuitos.dto.CategoryDTO;
import com.example.AulaParaMuitos.dto.ProductDTO;
import com.example.AulaParaMuitos.entities.Category;
import com.example.AulaParaMuitos.entities.Product;
import com.example.AulaParaMuitos.repositories.CategoryRepository;
import com.example.AulaParaMuitos.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    @Transactional
    public ProductDTO insert(ProductDTO dto){
        Product product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        for (CategoryDTO categoryDTO : dto.getCategories()) {
            Category category = categoryRepository.getReferenceById(categoryDTO.getId());
            //Category category = new Category();
            //category.setId(categoryDTO.getId());
            product.getCategories().add(category);
        }
        productRepository.save(product);

        return new ProductDTO(product);
    }


}
