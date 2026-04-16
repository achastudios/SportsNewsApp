package com.example.sportsnewsapp;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

// This creates the bookmark table in Room
@Entity(tableName = "bookmark_table")
public class NewsItemEntity {

    // This is the id for Room
    @PrimaryKey(autoGenerate = true)
    public int id;

    // These are the bookmarked story details
    public int newsId;
    public String title;
    public String category;
    public String description;
    public int imageResId;

    // This constructor sets bookmark values
    public NewsItemEntity(int newsId, String title, String category, String description, int imageResId) {
        this.newsId = newsId;
        this.title = title;
        this.category = category;
        this.description = description;
        this.imageResId = imageResId;
    }
}