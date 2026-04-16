package com.example.sportsnewsapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

// This fragment shows the saved bookmarks
public class BookmarkFragment extends Fragment implements OnNewsClickListener {

    // This stores the RecyclerView
    RecyclerView recycler_view;

    // This stores the Room database
    AppDatabase database;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        // This connects the fragment to the XML layout
        View view = inflater.inflate(R.layout.fragment_bookmark, container, false);

        // This connects the RecyclerView to the XML id
        recycler_view = view.findViewById(R.id.recycler_view);

        // This sets the layout manager
        recycler_view.setLayoutManager(new LinearLayoutManager(requireContext()));

        // This gets the database instance
        database = AppDatabase.getInstance(requireContext());

        // This gets all bookmarked stories from Room
        List<NewsItemEntity> bookmarkList = database.newsDao().getAllBookmarks();

        // This converts Room bookmark data into NewsItem objects
        List<NewsItem> newsList = new ArrayList<>();
        for (NewsItemEntity bookmark : bookmarkList) {
            newsList.add(new NewsItem(
                    bookmark.newsId,
                    bookmark.title,
                    bookmark.category,
                    bookmark.description,
                    bookmark.imageResId
            ));
        }

        // This creates the adapter
        NewsAdapter adapter = new NewsAdapter(newsList, this, false);

        // This connects the adapter to the RecyclerView
        recycler_view.setAdapter(adapter);

        return view;
    }

    @Override
    public void onNewsClick(NewsItem newsItem) {

        // This creates the detail fragment
        DetailFragment detailFragment = new DetailFragment();

        // This stores the selected story in a bundle
        Bundle bundle = new Bundle();
        bundle.putSerializable("selected_story", newsItem);
        detailFragment.setArguments(bundle);

        // This opens the detail fragment
        ((MainActivity) requireActivity()).loadFragment(detailFragment, true);
    }
}