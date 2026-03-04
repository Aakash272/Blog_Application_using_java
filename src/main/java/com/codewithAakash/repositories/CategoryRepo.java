package com.codewithAakash.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codewithAakash.entites.Category;

public interface CategoryRepo extends JpaRepository<Category,Integer> {

}
