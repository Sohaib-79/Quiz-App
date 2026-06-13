package com.example.quizapp;;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class HomeActivity extends AppCompatActivity {

    private String selectedCategory = null;
    private CardView[] categoryCards;
    private TextView[] categoryTexts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        categoryCards = new CardView[]{
                findViewById(R.id.cardScience),
                findViewById(R.id.cardHistory),
                findViewById(R.id.cardSports),
                findViewById(R.id.cardTechnology)
        };
        categoryTexts = new TextView[]{
                findViewById(R.id.tvScience),
                findViewById(R.id.tvHistory),
                findViewById(R.id.tvSports),
                findViewById(R.id.tvTechnology)
        };

        String[] categories = QuizData.CATEGORIES;

        for (int i = 0; i < categoryCards.length; i++) {
            final String cat = categories[i];
            final int idx = i;
            categoryCards[i].setOnClickListener(v -> {
                selectedCategory = cat;
                highlightSelected(idx);
            });
        }

        Button btnStart = findViewById(R.id.btnStart);
        btnStart.setOnClickListener(v -> {
            if (selectedCategory == null) {
                Toast.makeText(this, "Please select a category first!", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(this, QuizActivity.class);
            intent.putExtra("category", selectedCategory);
            startActivity(intent);
        });

        Button btnLeaderboard = findViewById(R.id.btnLeaderboard);
        btnLeaderboard.setOnClickListener(v ->
                startActivity(new Intent(this, LeaderboardActivity.class))
        );
    }

    private void highlightSelected(int selectedIdx) {
        for (int i = 0; i < categoryCards.length; i++) {
            if (i == selectedIdx) {
                categoryCards[i].setCardBackgroundColor(0x267C6AF7);
                categoryTexts[i].setTextColor(0xFF7C6AF7);
            } else {
                categoryCards[i].setCardBackgroundColor(0xFF13131A);
                categoryTexts[i].setTextColor(0xFF7878A0);
            }
        }
    }
}