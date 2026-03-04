package com.codewithAakash.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codewithAakash.entites.Post;
import com.codewithAakash.playload.PostDto;
import com.codewithAakash.services.PostService;
import java.util.List;
@RestController
@RequestMapping("/api/")
public class PostController {
     @Autowired
	private PostService postService;
     @PostMapping("/user/{userid}/category/{categoryId}/posts")
     public ResponseEntity<PostDto> createPost(
             @RequestBody PostDto postDto,
             @PathVariable Integer userid,
             @PathVariable Integer categoryId   
     ) {

         PostDto createPost = this.postService.createPost(postDto, userid, categoryId);
         return new ResponseEntity<>(createPost, HttpStatus.CREATED);
     }
     
     @GetMapping("/user/{userId}/posts")
     public ResponseEntity<List<PostDto>> getAllPostByUser(@PathVariable Integer userId){
         List<PostDto> res = this.postService.getAllPostByUser(userId);
         return new ResponseEntity<>(res, HttpStatus.OK);
     }
     @GetMapping("/category/{category_Id}/posts")
     public ResponseEntity<List<PostDto>> getAllPostByCategory(@PathVariable Integer category_Id){
	List<PostDto> res=this.postService.getAllPostByUser(category_Id);
	return new ResponseEntity<>(res,HttpStatus.OK);
    	 
     }
     
     @GetMapping("/posts")
     public ResponseEntity<List<PostDto>> getAllPost(){
		List<PostDto> res=this.postService.getAllPost();
		 return new ResponseEntity<>(res,HttpStatus.OK);
    	 
     }
}
