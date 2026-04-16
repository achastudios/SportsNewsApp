package com.example.sportsnewsapp;

import java.io.Serializable;

// This class stores one sports news item
public class NewsItem implements Serializable {

    // These variables store the story details
    public int id;
    public String title;
    public String category;
    public String description;
    public int imageResId;
    public boolean isBookmarked;

    // This constructor sets the news item values
    public NewsItem(int id, String title, String category, String description, int imageResId) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.description = description;
        this.imageResId = imageResId;
        this.isBookmarked = false;
    }
}