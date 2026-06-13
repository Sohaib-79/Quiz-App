package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // Get data from intent
        int score     = getIntent().getIntExtra("score", 0);
        int wrong     = getIntent().getIntExtra("wrong", 0);
        int total     = getIntent().getIntExtra("total", 5);
        String category = getIntent().getStringExtra("category");
        int skipped   = total - score - wrong;
        float pct     = (float) score / total;

        // ── Views ─────────────────────────────────────────────────
        TextView tvScore    = findViewById(R.id.tvScoreCircle);
        TextView tvMsg      = findViewById(R.id.tvResultMsg);
        TextView tvSub      = findViewById(R.id.tvResultSub);
        TextView tvCorrect  = findViewById(R.id.tvCorrect);
        TextView tvWrong    = findViewById(R.id.tvWrong);
        TextView tvSkipped  = findViewById(R.id.tvSkipped);
        Button   btnRetry   = findViewById(R.id.btnRetry);
        Button   btnLb      = findViewById(R.id.btnLeaderboard);
        Button   btnHome    = findViewById(R.id.btnHome);

        // ── Score circle ──────────────────────────────────────────
        tvScore.setText(score + "/" + total);
        int scoreColor = pct >= 0.8f ? 0xFF3EFFC8 : pct >= 0.5f ? 0xFF7C6AF7 : 0xFFFF4D6D;
        tvScore.setTextColor(scoreColor);

        // ── Message ───────────────────────────────────────────────
        String msg;
        if      (pct == 1f)   msg = "Perfect Score! 🎉";
        else if (pct >= 0.8f) msg = "Excellent! 🔥";
        else if (pct >= 0.6f) msg = "Good Job! 👍";
        else if (pct >= 0.4f) msg = "Keep Practicing 💪";
        else                  msg = "Better Luck Next Time 😅";
        tvMsg.setText(msg);

        // Icon for category
        String icon = "";
        for (int i = 0; i < QuizData.CATEGORIES.length; i++) {
            if (QuizData.CATEGORIES[i].equals(category)) icon = QuizData.CAT_ICONS[i];
        }
        tvSub.setText(score + " correct in " + icon + " " + category);

        // ── Stats ─────────────────────────────────────────────────
        tvCorrect.setText(String.valueOf(score));
        tvWrong.setText(String.valueOf(wrong));
        tvSkipped.setText(String.valueOf(skipped));

        // ── Save score ────────────────────────────────────────────
        String date = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
        ScoreManager.saveScore(this, new ScoreEntry(category, score, total, date));

        // ── Buttons ───────────────────────────────────────────────
        btnRetry.setOnClickListener(v -> {
            Intent intent = new Intent(this, QuizActivity.class);
            intent.putExtra("category", category);
            startActivity(intent);
            finish();
        });

        btnLb.setOnClickListener(v ->
                startActivity(new Intent(this, LeaderboardActivity.class))
        );

        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }
}