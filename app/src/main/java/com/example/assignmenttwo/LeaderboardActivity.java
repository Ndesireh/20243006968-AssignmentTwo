package com.example.assignmenttwo;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {
    private final int[] rows = {
            R.id.leaderboard_row1, R.id.leaderboard_row2, R.id.leaderboard_row3,
            R.id.leaderboard_row4, R.id.leaderboard_row5
    };
    private final int[] avatars = {
            R.id.iv_leaderboard_avatar1, R.id.iv_leaderboard_avatar2,
            R.id.iv_leaderboard_avatar3, R.id.iv_leaderboard_avatar4,
            R.id.iv_leaderboard_avatar5
    };
    private final int[] names = {
            R.id.tv_leaderboard_name1, R.id.tv_leaderboard_name2,
            R.id.tv_leaderboard_name3, R.id.tv_leaderboard_name4,
            R.id.tv_leaderboard_name5
    };
    private final int[] scores = {
            R.id.tv_leaderboard_score1, R.id.tv_leaderboard_score2,
            R.id.tv_leaderboard_score3, R.id.tv_leaderboard_score4,
            R.id.tv_leaderboard_score5
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScreenInsets.apply(this, R.layout.activity_leaderboard, R.id.leaderboard);
        Leaderboard leaderboard = Leaderboard.getInstance();
        leaderboard.initialize(this);
        ArrayList<Player> players = leaderboard.getLeaderboard();

        findViewById(R.id.tv_empty_leaderboard).setVisibility(
                players.isEmpty() ? View.VISIBLE : View.GONE);
        for (int i = 0; i < rows.length; i++) {
            View row = findViewById(rows[i]);
            if (i >= players.size()) {
                row.setVisibility(View.GONE);
                continue;
            }
            Player player = players.get(i);
            row.setVisibility(View.VISIBLE);
            ImageView avatar = findViewById(avatars[i]);
            TextView name = findViewById(names[i]);
            TextView score = findViewById(scores[i]);

            avatar.setImageDrawable(player.getPlayerAvatar());
            name.setText(getString(R.string.player_name_format, player.getPlayerName()));
            score.setText(getString(R.string.score_number, player.getPlayerScore()));
        }
    }
}
