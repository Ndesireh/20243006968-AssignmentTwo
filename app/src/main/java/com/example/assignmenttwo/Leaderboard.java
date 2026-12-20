package com.example.assignmenttwo;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

import androidx.appcompat.content.res.AppCompatResources;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Comparator;

public class Leaderboard {
    private static Leaderboard leaderboardInstance;
    private static final int MAX_LEADERBOARD_SIZE = 5;
    private static final String PREFERENCES_NAME = "leaderboard";
    private static final String KEY_SCORES = "scores";
    private final ArrayList<Player> leaderboard = new ArrayList<>();
    private SharedPreferences preferences;

    private Leaderboard() {}

    public static synchronized Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /** Load the saved scores once, so a fresh application still shows them. */
    public void initialize(Context context) {
        if (preferences != null) {
            return;
        }
        Context appContext = context.getApplicationContext();
        preferences = appContext.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE);
        String savedScores = preferences.getString(KEY_SCORES, "[]");
        try {
            JSONArray scores = new JSONArray(savedScores);
            for (int i = 0; i < scores.length(); i++) {
                JSONObject item = scores.getJSONObject(i);
                int resourceId = item.optInt("avatar", R.drawable.img_grey_mole);
                Drawable avatar;
                try {
                    avatar = AppCompatResources.getDrawable(appContext, resourceId);
                } catch (Resources.NotFoundException e) {
                    resourceId = R.drawable.img_grey_mole;
                    avatar = AppCompatResources.getDrawable(appContext, resourceId);
                }
                leaderboard.add(new Player(item.getString("name"), avatar,
                        item.getInt("score"), resourceId));
            }
        } catch (JSONException e) {
            leaderboard.clear();
        }
        sortAndTrim();
    }

    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        sortAndTrim();
        saveScores();
    }

    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }

    private void sortAndTrim() {
        leaderboard.sort(Comparator.comparingInt(Player::getPlayerScore).reversed());
        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    private void saveScores() {
        if (preferences == null) {
            return;
        }
        JSONArray scores = new JSONArray();
        try {
            for (Player player : leaderboard) {
                JSONObject item = new JSONObject();
                item.put("name", player.getPlayerName());
                item.put("score", player.getPlayerScore());
                int resourceId = player.getAvatarResourceId();
                item.put("avatar", resourceId == 0 ? R.drawable.img_grey_mole : resourceId);
                scores.put(item);
            }
            preferences.edit().putString(KEY_SCORES, scores.toString()).apply();
        } catch (JSONException e) {
            // Keep the current in-memory scores if serialization fails.
        }
    }
}
