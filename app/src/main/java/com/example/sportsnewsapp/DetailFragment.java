package com.example.sportsnewsapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

// This fragment shows the full story details
public class DetailFragment extends Fragment implements OnNewsClickListener {

    // These variables connect to the XML views
    ImageView detail_image;
    TextView title_value, description_value;
    Button bookmark_button;
    RecyclerView related_recycler_view;

    // This stores the selected story
    NewsItem selectedStory;

    // This stores the database instance
    AppDatabase database;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        // This connects the fragment to the XML layout
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        // These lines connect Java variables to XML ids
        detail_image = view.findViewById(R.id.detail_image);
        title_value = view.findViewById(R.id.title_value);
        description_value = view.findViewById(R.id.description_value);
        bookmark_button = view.findViewById(R.id.bookmark_button);
        related_recycler_view = view.findViewById(R.id.related_recycler_view);

        // This gets the database instance
        database = AppDatabase.getInstance(requireContext());

        // This gets the selected story from the bundle
        if (getArguments() != null) {
            selectedStory = (NewsItem) getArguments().getSerializable("selected_story");
        }

        // This checks if a story exists before showing it
        if (selectedStory != null) {
            detail_image.setImageResource(selectedStory.imageResId);
            title_value.setText(selectedStory.title);
            description_value.setText(selectedStory.description);
        }

        // This saves the story into bookmarks
        bookmark_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // This checks if the story is already bookmarked
                NewsItemEntity existingBookmark = database.newsDao().getBookmarkByNewsId(selectedStory.id);

                if (existingBookmark == null) {

                    // This creates the bookmark object
                    NewsItemEntity bookmark = new NewsItemEntity(
                            selectedStory.id,
                            selectedStory.title,
                            selectedStory.category,
                            selectedStory.description,
                            selectedStory.imageResId
                    );

                    // This saves the bookmark into Room
                    database.newsDao().insert(bookmark);

                    // This shows a success message
                    Toast.makeText(requireContext(), "Story bookmarked successfully", Toast.LENGTH_SHORT).show();
                } else {

                    // This shows a message if it already exists
                    Toast.makeText(requireContext(), "Story already bookmarked", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // This sets the layout manager for related stories
        related_recycler_view.setLayoutManager(new LinearLayoutManager(requireContext()));

        // This gets the related stories list
        List<NewsItem> relatedList = getRelatedStories();

        // This creates the adapter
        NewsAdapter adapter = new NewsAdapter(relatedList, this, false);

        // This connects the adapter to the RecyclerView
        related_recycler_view.setAdapter(adapter);

        return view;
    }

    // This method gets related stories with the same category
    private List<NewsItem> getRelatedStories() {

        // This list stores the related stories
        List<NewsItem> relatedList = new ArrayList<>();

        // This gets all stories from the dummy list
        List<NewsItem> allStories = NewsData.getLatestStories();

        // This checks each story
        for (NewsItem newsItem : allStories) {
            if (!TextUtils.equals(newsItem.title, selectedStory.title)
                    && newsItem.category.equals(selectedStory.category)) {
                relatedList.add(newsItem);
            }
        }

        return relatedList;
    }

    @Override
    public void onNewsClick(NewsItem newsItem) {

        // This creates a new detail fragment
        DetailFragment detailFragment = new DetailFragment();

        // This sends the selected story to the new fragment
        Bundle bundle = new Bundle();
        bundle.putSerializable("selected_story", newsItem);
        detailFragment.setArguments(bundle);

        // This opens the new detail fragment
        ((MainActivity) requireActivity()).loadFragment(detailFragment, true);
    }
}