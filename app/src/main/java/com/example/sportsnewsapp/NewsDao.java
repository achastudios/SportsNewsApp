package com.example.sportsnewsapp;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

// This DAO handles bookmark database actions
@Dao
public interface NewsDao {

    // This inserts a bookmarked story
    @Insert
    void insert(NewsItemEntity newsItemEntity);

    // This deletes a bookmarked story
    @Delete
    void delete(NewsItemEntity newsItemEntity);

    // This gets all bookmarked stories
    @Query("SELECT * FROM bookmark_table")
    List<NewsItemEntity> getAllBookmarks();

    // This checks if a story is already bookmarked
    @Query("SELECT * FROM bookmark_table WHERE newsId = :newsId LIMIT 1")
    NewsItemEntity getBookmarkByNewsId(int newsId);
}