package com.codewithAakash.services;
import java.util.List;
import java.util.ArrayList;

import com.codewithAakash.entites.Post;
import com.codewithAakash.playload.PostDto;

public interface PostService {

	//create
	PostDto createPost(PostDto postDto,Integer user_Id,Integer category_Id);
	
	//update
	
	Post updatePost(PostDto postDto,Integer post_Id);
	
	//
	void deletePost(Integer post_Id);
	
	//get ALL user
	List<PostDto> getAllPost();
	
	// get single post of user
	PostDto getPostById(Integer post_Id);
	
	//get all post by user
List<PostDto> getAllPostByUser(Integer user_Id);

//get All post by category

List<PostDto> getAllPostByCategory(Integer category_Id);

//search post
ArrayList<Post> searchPosts(String keyword);
	
}
