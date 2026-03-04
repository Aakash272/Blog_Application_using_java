package com.codewithAakash.repositories;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codewithAakash.entites.Category;
import com.codewithAakash.entites.Post;
import com.codewithAakash.entites.User;
import com.codewithAakash.playload.PostDto;

import java.util.List;

public interface PostRepo extends JpaRepository<Post,Integer> {
	List<Post> findByUser(User user);
	List<Post> findByCategory(Category category);
    
}
