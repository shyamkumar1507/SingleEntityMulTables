package com.example.repositories;

import com.example.entity.AllergensAsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AllergensRepository extends JpaRepository<AllergensAsEntity, Long> {
}
