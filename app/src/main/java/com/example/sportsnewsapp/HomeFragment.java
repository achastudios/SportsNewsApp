package com.example.sportsnewsapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

// This fragment shows featured stories and latest news
public class HomeFragment extends Fragment implements OnNewsClickListener {

    // These variables connect to the XML views
    RecyclerView featured_recycler_view, latest_recycler_view;
    EditText search_input;
    Button bookmark_button;

    // These store the adapters and story lists
    NewsAdapter featuredAdapter, latestAdapter;
    List<NewsItem> fullLatestList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        // This connects the fragment to the XML layout
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // These lines connect Java variables to XML ids
        featured_recycler_view = view.findViewById(R.id.featured_recycler_view);
        latest_recycler_view = view.findViewById(R.id.latest_recycler_view);
        search_input = view.findViewById(R.id.search_input);
        bookmark_button = view.findViewById(R.id.bookmark_button);

        // This gets the hardcoded story lists
        List<NewsItem> featuredList = NewsData.getFeaturedStories();
        fullLatestList = NewsData.getLatestStories();

        // This sets the layout manager for the horizontal featured list
        featured_recycler_view.setLayoutManager(
                new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));

        // This sets the layout manager for the vertical latest list
        latest_recycler_view.setLayoutManager(new LinearLayoutManager(requireContext()));

        // These lines create the adapters
        featuredAdapter = new NewsAdapter(featuredList, this, true);
        latestAdapter = new NewsAdapter(new ArrayList<>(fullLatestList), this, false);

        // These lines connect the adapters to the RecyclerViews
        featured_recycler_view.setAdapter(featuredAdapter);
        latest_recycler_view.setAdapter(latestAdapter);

        // This opens the bookmark screen
        bookmark_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ((MainActivity) requireActivity()).loadFragment(new BookmarkFragment(), true);
            }
        });

        // This filters the latest stories while the user types
        search_input.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterStories(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        return view;
    }

    // This method filters stories by category
    private void filterStories(String keyword) {

        // This list stores the filtered stories
        List<NewsItem> filteredList = new ArrayList<>();

        // This checks each story category
        for (NewsItem newsItem : fullLatestList) {
            if (newsItem.category.toLowerCase().contains(keyword.toLowerCase())) {
                filteredList.add(newsItem);
            }
        }

        // This restores the full list if the search box is empty
        if (keyword.trim().isEmpty()) {
            filteredList = new ArrayList<>(fullLatestList);
        }

        // This updates the RecyclerView
        latestAdapter.updateList(filteredList);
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