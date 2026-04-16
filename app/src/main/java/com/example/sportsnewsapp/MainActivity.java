package com.example.sportsnewsapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

// This is the main activity of the app
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // This runs when the app starts
        super.onCreate(savedInstanceState);

        // This connects this Java file to activity_main.xml
        setContentView(R.layout.activity_main);

        // This loads the home fragment when the app first opens
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment(), false);
        }
    }

    // This method changes the fragment on the screen
    public void loadFragment(Fragment fragment, boolean addToBackStack) {

        // This checks if the fragment should be added to back stack
        if (addToBackStack) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit();
        } else {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
        }
    }
}