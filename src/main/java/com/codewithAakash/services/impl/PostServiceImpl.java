package com.codewithAakash.services.impl;
import java.util.List;

import java.util.ArrayList;

import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codewithAakash.entites.Post;
import com.codewithAakash.entites.User;
import com.codewithAakash.entites.Category;
import com.codewithAakash.exception.ResoureNotExpection;
import com.codewithAakash.playload.PostDto;
import com.codewithAakash.repositories.CategoryRepo;
import com.codewithAakash.repositories.PostRepo;
import com.codewithAakash.repositories.UserRepo;
import com.codewithAakash.services.PostService;


@Service
public  class PostServiceImpl implements PostService {

    @Autowired
    private PostRepo postRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private CategoryRepo categoryRepo;
    
    @Autowired
    private UserRepo userRepo;
//    @Override
//    public Post createPost(PostDto postDto) {
//        Post post = this.dtoToPost(postDto);
//        Post savedPost = this.postRepo.save(post);
//        return savedPost;
//    }

    @Override
    public 	PostDto createPost(PostDto postDto, Integer user_Id,Integer category_Id) {
        User user = this.userRepo.findById(user_Id)
                .orElseThrow(() -> new ResoureNotExpection("User", "Id", user_Id));
        Category category = this.categoryRepo.findById(category_Id)
                .orElseThrow(() -> new ResoureNotExpection("category", "Id", category_Id));

        Post post=this.modelMapper.map(postDto,Post.class);
        post.setImage("default.png");
   
        post.setUser(user);
        post.setCategory(category);
        Post ans=this.postRepo.save(post);
        
      return this.modelMapper.map(ans,PostDto.class);
    }

    @Override
    public void deletePost(Integer post_Id) {
        Post post = this.postRepo.findById(post_Id)
                .orElseThrow(() -> new ResoureNotExpection("Post", "Id", post_Id));
        this.postRepo.delete(post);
    }

    @Override
    public List<PostDto> getAllPost() {
    	
        List<Post> a=this.postRepo.findAll();
        List<PostDto> res= a.stream().map((post)->this.modelMapper.map(post,PostDto.class)).collect(Collectors.toList());
        return res;
    }

    @Override
    public PostDto getPostById(Integer post_Id) {
        return null;
    }


    // Helper method to convert DTO to entity
    private Post dtoToPost(PostDto postDto) {
        return this.modelMapper.map(postDto, Post.class);
    }

	@Override
	public List<PostDto> getAllPostByUser(Integer user_Id) {
		User user = this.userRepo.findById(user_Id)
                .orElseThrow(() -> new ResoureNotExpection("user_Id","Id",user_Id));
    List<Post> posts= this.postRepo.findByUser(user);
   List<PostDto> res= posts.stream().map((post)->this.modelMapper.map(post,PostDto.class)).collect(Collectors.toList());
	return  res;
	}

	@Override
	public List<PostDto> getAllPostByCategory(Integer category_Id) {
		 Category category = this.categoryRepo.findById(category_Id)
	                .orElseThrow(() -> new ResoureNotExpection("category", "Id", category_Id));
        List<Post> posts= this.postRepo.findByCategory(category);
       List<PostDto> res= posts.stream().map((post)->this.modelMapper.map(post,PostDto.class)).collect(Collectors.toList());
		return  res;
	}

	@Override
	public ArrayList<Post> searchPosts(String keyword) {
		// TODO Auto-generated method stub
		return null;
	}



	@Override
	public Post updatePost(PostDto postDto, Integer post_Id) {
		// TODO Auto-generated method stub
		return null;
	}
}