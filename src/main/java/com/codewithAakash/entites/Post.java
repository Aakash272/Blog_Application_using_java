package com.codewithAakash.entites;

import jakarta.persistence.*;

@Entity
@Table(name="Post")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer post_Id;

    private String Title;

    private String Content;

    private String Image;

    private String Date;

    // Each post has one category
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id") // FK column in Post table
    private Category category;

    // Each post is created by one user
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id") // FK column in Post table
    private User user;

    // Getters and Setters
    public Integer getPost_Id() { return post_Id; }
    public void setPost_Id(Integer post_Id) { this.post_Id = post_Id; }

    public String getTitle() { return Title; }
    public void setTitle(String title) { Title = title; }

    public String getContent() { return Content; }
    public void setContent(String content) { Content = content; }

    public String getImage() { return Image; }
    public void setImage(String image) { Image = image; }

    public String getDate() { return Date; }
    public void setDate(String date) { Date = date; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}