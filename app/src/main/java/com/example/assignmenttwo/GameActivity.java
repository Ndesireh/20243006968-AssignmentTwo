package com.example.assignmenttwo;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class GameActivity extends AppCompatActivity {
    private GameLogic gameLogic;
    private boolean newRound;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScreenInsets.apply(this, R.layout.activity_game, R.id.game);

        int[] holeIds = {
                R.id.iv_without_mole_01, R.id.iv_without_mole_02, R.id.iv_without_mole_03,
                R.id.iv_without_mole_04, R.id.iv_without_mole_05, R.id.iv_without_mole_06,
                R.id.iv_without_mole_07, R.id.iv_without_mole_08, R.id.iv_without_mole_09
        };
        ArrayList<ImageView> moleViews = new ArrayList<>();
        for (int id : holeIds) {
            moleViews.add(findViewById(id));
        }
        TextView scoreText = findViewById(R.id.tv_score_text);
        TextView timerText = findViewById(R.id.tv_timer_text);
        gameLogic = new GameLogic(this, moleViews, scoreText, timerText);
        newRound = savedInstanceState == null;
        if (!newRound) {
            gameLogic.restoreState(savedInstanceState);
        }

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Cancel the timer before the exit animation begins.
                gameLogic.stopGame();
                finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (isFinishing()) {
            return;
        }
        if (newRound) {
            newRound = false;
            gameLogic.startGame();
        } else {
            gameLogic.resumeGame();
        }
    }

    @Override
    protected void onPause() {
        gameLogic.pauseGame();
        super.onPause();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        gameLogic.saveState(outState);
        super.onSaveInstanceState(outState);
    }

    @Override
    protected void onDestroy() {
        gameLogic.stopGame();
        super.onDestroy();
    }
}
