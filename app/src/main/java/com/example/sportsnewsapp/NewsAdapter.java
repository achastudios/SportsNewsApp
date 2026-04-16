package com.example.sportsnewsapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// This adapter shows the sports stories
public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.NewsViewHolder> {

    // This list stores all stories
    List<NewsItem> newsList;

    // This stores the click listener
    OnNewsClickListener listener;

    // This stores which row layout should be used
    boolean isHorizontal;

    // This constructor receives the list, listener, and layout type
    public NewsAdapter(List<NewsItem> newsList, OnNewsClickListener listener, boolean isHorizontal) {
        this.newsList = newsList;
        this.listener = listener;
        this.isHorizontal = isHorizontal;
    }

    @NonNull
    @Override
    public NewsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        // This checks which layout file should be loaded
        int layoutId;

        // This uses the horizontal layout for featured stories
        if (isHorizontal) {
            layoutId = R.layout.news_item_horizontal;
        } else {

            // This uses the vertical layout for latest stories, bookmarks, and related stories
            layoutId = R.layout.news_item_vertical;
        }

        // This loads the correct row layout
        View view = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);

        return new NewsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NewsViewHolder holder, int position) {

        // This gets the current story
        NewsItem newsItem = newsList.get(position);

        // These lines show the story details
        holder.title_value.setText(newsItem.title);
        holder.category_value.setText("Category: " + newsItem.category);
        holder.story_image.setImageResource(newsItem.imageResId);

        // This runs when the user taps the card
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onNewsClick(newsItem);
            }
        });
    }

    @Override
    public int getItemCount() {

        // This returns the total number of items
        return newsList.size();
    }

    // This updates the list after filtering
    public void updateList(List<NewsItem> filteredList) {
        newsList = filteredList;
        notifyDataSetChanged();
    }

    // This ViewHolder stores the row views
    public static class NewsViewHolder extends RecyclerView.ViewHolder {

        // These variables store the row views
        TextView title_value, category_value;
        ImageView story_image;

        public NewsViewHolder(@NonNull View itemView) {
            super(itemView);

            // These lines connect the views to XML ids
            title_value = itemView.findViewById(R.id.title_value);
            category_value = itemView.findViewById(R.id.category_value);
            story_image = itemView.findViewById(R.id.story_image);
        }
    }
}