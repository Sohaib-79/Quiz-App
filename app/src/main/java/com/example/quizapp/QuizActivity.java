package com.example.quizapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import java.util.Map;

public class QuizActivity extends AppCompatActivity {

    // ── State ────────────────────────────────────────────────────
    private String category;
    private Question[] questions;
    private int currentIdx   = 0;
    private int score        = 0;
    private int wrongCount   = 0;
    private String selected  = null;
    private CountDownTimer countDownTimer;
    private int timeLeft     = 15;

    // ── Views ────────────────────────────────────────────────────
    private TextView tvCategory, tvQNumber, tvScore, tvTimer, tvQuestion, tvFeedback;
    private ProgressBar progressBar, timerBar;
    private Button[] optionBtns;
    private TextView[] optionLabels;

    // ── Colors ───────────────────────────────────────────────────
    private static final int COLOR_SURFACE  = 0xFF13131A;
    private static final int COLOR_CORRECT  = 0xFF3EFFC8;
    private static final int COLOR_WRONG    = 0xFFFF4D6D;
    private static final int COLOR_WARN     = 0xFFFFD166;
    private static final int COLOR_ACCENT3  = 0xFF6AF7C8;
    private static final int COLOR_TEXT     = 0xFFEEEEF5;
    private static final int COLOR_MUTED    = 0xFF7878A0;
    private static final int COLOR_BORDER   = 0xFF2A2A3D;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        // Get category from intent
        category  = getIntent().getStringExtra("category");
        Map<String, Question[]> allQ = QuizData.getAllQuestions();
        questions = allQ.get(category);

        // Bind views
        tvCategory  = findViewById(R.id.tvCategory);
        tvQNumber   = findViewById(R.id.tvQNumber);
        tvScore     = findViewById(R.id.tvScore);
        tvTimer     = findViewById(R.id.tvTimer);
        tvQuestion  = findViewById(R.id.tvQuestion);
        tvFeedback  = findViewById(R.id.tvFeedback);
        progressBar = findViewById(R.id.progressBar);
        timerBar    = findViewById(R.id.timerBar);

        optionBtns = new Button[]{
                findViewById(R.id.btnOption0),
                findViewById(R.id.btnOption1),
                findViewById(R.id.btnOption2),
                findViewById(R.id.btnOption3)
        };
        optionLabels = new TextView[]{
                findViewById(R.id.tvLabel0),
                findViewById(R.id.tvLabel1),
                findViewById(R.id.tvLabel2),
                findViewById(R.id.tvLabel3)
        };

        // Get icon for category
        String icon = "";
        for (int i = 0; i < QuizData.CATEGORIES.length; i++) {
            if (QuizData.CATEGORIES[i].equals(category)) icon = QuizData.CAT_ICONS[i];
        }
        tvCategory.setText(icon + " " + category);

        progressBar.setMax(questions.length);
        loadQuestion();
    }

    // ── Load current question ────────────────────────────────────
    private void loadQuestion() {
        selected = null;
        tvFeedback.setText("");
        tvQNumber.setText("Q" + (currentIdx + 1) + "/" + questions.length);
        tvScore.setText("⭐ " + score);
        progressBar.setProgress(currentIdx);

        Question q = questions[currentIdx];
        tvQuestion.setText(q.getQuestion());

        String[] opts = q.getOptions();
        String[] labels = {"A", "B", "C", "D"};
        for (int i = 0; i < optionBtns.length; i++) {
            optionBtns[i].setText(opts[i]);
            optionBtns[i].setEnabled(true);
            optionBtns[i].setBackgroundColor(COLOR_SURFACE);
            optionBtns[i].setTextColor(COLOR_TEXT);
            optionLabels[i].setText(labels[i]);
            optionLabels[i].setTextColor(COLOR_MUTED);
            final int idx = i;
            optionBtns[i].setOnClickListener(v -> onOptionSelected(opts[idx]));
        }

        startTimer();
    }

    // ── Timer ────────────────────────────────────────────────────
    private void startTimer() {
        if (countDownTimer != null) countDownTimer.cancel();
        timeLeft = 15;
        timerBar.setMax(15);
        timerBar.setProgress(15);

        countDownTimer = new CountDownTimer(15000, 1000) {
            @Override
            public void onTick(long ms) {
                timeLeft = (int)(ms / 1000);
                timerBar.setProgress(timeLeft);
                tvTimer.setText(timeLeft + "s");

                // Color change based on time
                if (timeLeft <= 5) {
                    tvTimer.setTextColor(COLOR_WRONG);
                    timerBar.setProgressTintList(android.content.res.ColorStateList.valueOf(COLOR_WRONG));
                } else if (timeLeft <= 8) {
                    tvTimer.setTextColor(COLOR_WARN);
                    timerBar.setProgressTintList(android.content.res.ColorStateList.valueOf(COLOR_WARN));
                } else {
                    tvTimer.setTextColor(COLOR_ACCENT3);
                    timerBar.setProgressTintList(android.content.res.ColorStateList.valueOf(COLOR_ACCENT3));
                }
            }

            @Override
            public void onFinish() {
                tvTimer.setText("0s");
                tvFeedback.setText("⏰ Time's up!");
                tvFeedback.setTextColor(COLOR_WRONG);
                disableOptions();
                wrongCount++;
                selected = "__timeout__";
                advanceDelayed();
            }
        }.start();
    }

    // ── Option selected ──────────────────────────────────────────
    private void onOptionSelected(String opt) {
        if (selected != null) return;
        if (countDownTimer != null) countDownTimer.cancel();

        selected = opt;
        disableOptions();

        Question q = questions[currentIdx];
        String correct = q.getAnswer();

        for (int i = 0; i < optionBtns.length; i++) {
            String btnText = optionBtns[i].getText().toString();
            if (btnText.equals(correct)) {
                // Highlight correct
                optionBtns[i].setBackgroundColor(0x203EFFC8);
                optionBtns[i].setTextColor(COLOR_CORRECT);
                optionLabels[i].setTextColor(COLOR_CORRECT);
            } else if (btnText.equals(opt)) {
                // Highlight wrong selection
                optionBtns[i].setBackgroundColor(0x20FF4D6D);
                optionBtns[i].setTextColor(COLOR_WRONG);
                optionLabels[i].setTextColor(COLOR_WRONG);
            }
        }

        if (opt.equals(correct)) {
            score++;
            tvFeedback.setText("✓ Correct!");
            tvFeedback.setTextColor(COLOR_CORRECT);
        } else {
            wrongCount++;
            tvFeedback.setText("✗ Answer: " + correct);
            tvFeedback.setTextColor(COLOR_WRONG);
        }

        tvScore.setText("⭐ " + score);
        advanceDelayed();
    }

    // ── Advance to next question after delay ─────────────────────
    private void advanceDelayed() {
        timerBar.postDelayed(() -> {
            currentIdx++;
            if (currentIdx >= questions.length) {
                // Go to result screen
                Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
                intent.putExtra("score",    score);
                intent.putExtra("wrong",    wrongCount);
                intent.putExtra("total",    questions.length);
                intent.putExtra("category", category);
                startActivity(intent);
                finish();
            } else {
                loadQuestion();
            }
        }, 1200);
    }

    // ── Disable all option buttons ───────────────────────────────
    private void disableOptions() {
        for (Button btn : optionBtns) btn.setEnabled(false);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) countDownTimer.cancel();
    }
}