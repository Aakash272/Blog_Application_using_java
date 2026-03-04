package com.codewithAakash.playload;

import java.sql.Date;

import com.codewithAakash.entites.Category;
import com.codewithAakash.entites.User;

public class PostDto {

    private String title;
    private String content;
    private String imageName = "default.png";
    private Date date;
    private CategoryDto category;
    private UserDto user;

    // ---------- Getters ----------

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getImageName() {
        return imageName;
    }

    // ---------- Setters ----------

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }
    public Date getDate() {
    	return date;
    }
    public void setDate() {
    	this.date=date;
    }
}