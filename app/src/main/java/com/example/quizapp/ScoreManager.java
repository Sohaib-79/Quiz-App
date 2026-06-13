package com.example.quizapp;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// ── ScoreEntry model ─────────────────────────────────────────────
class ScoreEntry {
    String category;
    int score;
    int total;
    String date;

    ScoreEntry(String category, int score, int total, String date) {
        this.category = category;
        this.score    = score;
        this.total    = total;
        this.date     = date;
    }
}

// ── ScoreManager (replaces AsyncStorage) ────────────────────────
public class ScoreManager {

    private static final String PREFS_NAME = "QuizAppPrefs";
    private static final String KEY_SCORES = "quiz_scores_v1";

    public static List<ScoreEntry> getScores(Context ctx) {
        List<ScoreEntry> list = new ArrayList<>();
        try {
            SharedPreferences prefs = ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            String raw = prefs.getString(KEY_SCORES, "[]");
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.getJSONObject(i);
                list.add(new ScoreEntry(
                        obj.getString("category"),
                        obj.getInt("score"),
                        obj.getInt("total"),
                        obj.getString("date")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public static void saveScore(Context ctx, ScoreEntry entry) {
        try {
            List<ScoreEntry> list = getScores(ctx);
            list.add(entry);
            // Sort descending by score
            Collections.sort(list, (a, b) -> b.score - a.score);
            // Keep only top 10
            if (list.size() > 10) list = list.subList(0, 10);

            JSONArray arr = new JSONArray();
            for (ScoreEntry s : list) {
                JSONObject obj = new JSONObject();
                obj.put("category", s.category);
                obj.put("score",    s.score);
                obj.put("total",    s.total);
                obj.put("date",     s.date);
                arr.put(obj);
            }
            SharedPreferences prefs = ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            prefs.edit().putString(KEY_SCORES, arr.toString()).apply();
        } catch (Exception e) { e.printStackTrace(); }
    }
}