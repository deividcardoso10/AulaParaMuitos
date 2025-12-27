package com.example.AulaParaMuitos.repositories;

import com.example.AulaParaMuitos.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
}
