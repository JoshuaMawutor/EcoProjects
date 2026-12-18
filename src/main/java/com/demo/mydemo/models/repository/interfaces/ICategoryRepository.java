package com.demo.mydemo.models.repository.interfaces;

import com.demo.mydemo.domain.entitties.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICategoryRepository extends JpaRepository<Category, Integer> {
}
