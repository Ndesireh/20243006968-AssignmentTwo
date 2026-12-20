package com.example.assignmenttwo;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PlayerActivity extends AppCompatActivity {
    public static final String EXTRA_SCORE = "com.example.assignmenttwo.FINAL_SCORE";
    private TextView tv_playerscore;
    private int finalScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScreenInsets.apply(this, R.layout.activity_player, R.id.player);
        tv_playerscore = findViewById(R.id.tv_playerscore);
        finalScore = getIntent().getIntExtra(EXTRA_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_format, finalScore));
    }
}
