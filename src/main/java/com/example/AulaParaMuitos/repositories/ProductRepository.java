package com.example.AulaParaMuitos.repositories;

import com.example.AulaParaMuitos.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
