package com.example.assignmenttwo;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScreenInsets.apply(this, R.layout.activity_main, R.id.main);
        Leaderboard.getInstance().initialize(this);
    }

    public void onClickPlay(View view) {
        startActivity(new Intent(this, GameActivity.class));
    }

    public void onClickLeaderboard(View view) {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }

}
