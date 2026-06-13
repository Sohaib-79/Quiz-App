package com.example.quizapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        LinearLayout listContainer = findViewById(R.id.listContainer);
        TextView tvEmpty           = findViewById(R.id.tvEmpty);
        Button btnBack             = findViewById(R.id.btnBack);

        List<ScoreEntry> scores = ScoreManager.getScores(this);

        if (scores.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            listContainer.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            listContainer.setVisibility(View.VISIBLE);

            String[] medals = {"🥇", "🥈", "🥉"};

            for (int i = 0; i < scores.size(); i++) {
                ScoreEntry s = scores.get(i);

                // Inflate item row
                View row = LayoutInflater.from(this)
                        .inflate(R.layout.item_leaderboard, listContainer, false);

                TextView tvRank  = row.findViewById(R.id.tvRank);
                TextView tvCat   = row.findViewById(R.id.tvCat);
                TextView tvDate  = row.findViewById(R.id.tvDate);
                TextView tvScore = row.findViewById(R.id.tvScore);

                // Icon for category
                String icon = "";
                for (int j = 0; j < QuizData.CATEGORIES.length; j++) {
                    if (QuizData.CATEGORIES[j].equals(s.category)) icon = QuizData.CAT_ICONS[j];
                }

                tvRank.setText(i < 3 ? medals[i] : "#" + (i + 1));
                tvCat.setText(icon + " " + s.category);
                tvDate.setText(s.date);
                tvScore.setText(s.score + "/" + s.total);

                // Highlight top 3
                if (i < 3) {
                    row.setBackgroundColor(0x157C6AF7);
                    tvRank.setTextColor(0xFF7C6AF7);
                    tvScore.setTextColor(0xFF7C6AF7);
                }

                listContainer.addView(row);
            }
        }

        btnBack.setOnClickListener(v -> finish());
    }
}