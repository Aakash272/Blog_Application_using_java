package com.codewithAakash.playload;

public class CategoryDto {

    private Integer category_id;

    private String categoryTitle;

    private String categoryDiscription;

    // Getter and Setter for category_id
    public Integer getCategory_id() {
        return category_id;
    }

    public void setCategory_id(Integer category_id) {
        this.category_id = category_id;
    }

    // Getter and Setter for categoryTitle
    public String getCategoryTitle() {
        return categoryTitle;
    }

    public void setCategoryTitle(String categoryTitle) {
        this.categoryTitle = categoryTitle;
    }

    // Getter and Setter for categoryDiscription
    public String getCategoryDiscription() {
        return categoryDiscription;
    }

    public void setCategoryDiscription(String categoryDiscription) {
        this.categoryDiscription = categoryDiscription;
    }
}