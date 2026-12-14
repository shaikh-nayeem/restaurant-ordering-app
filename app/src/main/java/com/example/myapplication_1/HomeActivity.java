package com.example.myapplication_1;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    EditText searchBar;
    Button favoritesButton, historyButton, followingButton;
    ImageView bannerImage, category1, category2, category3;
    ImageView navHome, navSearch, navCart, navProfile;
    LinearLayout foodCard1, foodCard2;
    TextView brand1, name1, price1, brand2, name2, price2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);  // Make sure this matches your XML file name

        // Bind views (sample bindings; optional for now unless needed for logic)
        searchBar = findViewById(R.id.searchBar); // You'll need to add android:id to the EditText
        favoritesButton = findViewById(R.id.favoritesButton); // Add IDs to buttons
        historyButton = findViewById(R.id.historyButton);
        followingButton = findViewById(R.id.followingButton);

        // Example: Set placeholder text programmatically
        if (searchBar != null) {
            searchBar.setHint("Search food...");
        }
    }
}
