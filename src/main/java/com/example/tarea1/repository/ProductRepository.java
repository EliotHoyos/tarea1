package com.example.tarea1.repository;

import com.example.tarea1.entity.product;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends ReactiveCrudRepository<product, Long> {
}
