package com.example.sportsnewsapp;

import java.util.ArrayList;
import java.util.List;

// This class stores the hardcoded dummy data
public class NewsData {

    // This returns the featured match list
    public static List<NewsItem> getFeaturedStories() {
        List<NewsItem> featuredList = new ArrayList<>();

        featuredList.add(new NewsItem(1, "Football Final Tonight", "Football",
                "The two top teams will compete tonight in the final match.", R.drawable.football1));

        featuredList.add(new NewsItem(2, "Basketball Finals Preview", "Basketball",
                "A preview of the major basketball finals and top players to watch.", R.drawable.basketball1));

        featuredList.add(new NewsItem(3, "Cricket Series Decider", "Cricket",
                "The final cricket match will decide the winner of the series.", R.drawable.cricket1));

        return featuredList;
    }

    // This returns the latest news list
    public static List<NewsItem> getLatestStories() {
        List<NewsItem> latestList = new ArrayList<>();

        latestList.add(new NewsItem(4, "Football Club Signs New Striker", "Football",
                "A leading striker has officially signed with the club this week.", R.drawable.football2));

        latestList.add(new NewsItem(5, "Basketball Team Wins Fifth Game", "Basketball",
                "The team secured a fifth straight win with strong defense.", R.drawable.basketball2));

        latestList.add(new NewsItem(6, "Cricket Captain Scores Century", "Cricket",
                "The captain delivered a match-winning century in the latest game.", R.drawable.cricket2));

        latestList.add(new NewsItem(7, "Football Derby Ends in Draw", "Football",
                "A tense derby match ended with both teams sharing points.", R.drawable.football1));

        latestList.add(new NewsItem(8, "Basketball Rookie Breaks Record", "Basketball",
                "A rookie player broke the season scoring record last night.", R.drawable.basketball1));

        latestList.add(new NewsItem(9, "Cricket Team Announces Squad", "Cricket",
                "The cricket board has announced the squad for the next tour.", R.drawable.cricket1));

        return latestList;
    }
}