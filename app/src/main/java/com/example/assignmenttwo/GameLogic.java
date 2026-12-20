package com.example.assignmenttwo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

public class GameLogic {
    private static final long MOLE_DISPLAY_TIME = 1000L;
    private static final long GAME_DURATION = 30000L;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex = -1;
    private final Handler moleHandler = new Handler(Looper.getMainLooper());
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private final Random random = new Random();
    private final ArrayList<Mole> moles = new ArrayList<>();
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private boolean isGameRunning;
    private long deadline;
    private final Context context;

    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        scoreTextView = scoreText;
        timerTextView = timerText;

        if (moleViews.size() != 9) {
            throw new IllegalArgumentException("The game requires nine holes.");
        }
        for (int i = 0; i < moleViews.size(); i++) {
            Mole mole = new Mole(i, moleViews.get(i));
            moles.add(mole);
            mole.getImageView().setOnClickListener(view -> onMoleClicked(mole));
        }
    }

    public void startGame() {
        stopGame();
        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000);
        isGameRunning = true;
        deadline = SystemClock.elapsedRealtime() + GAME_DURATION;
        updateScoreText();
        updateTimerText();
        startTimer();
        startMoleLoop();
    }

    public void startTimer() {
        if (!isGameRunning) {
            return;
        }
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        long remaining = Math.max(0L, deadline - SystemClock.elapsedRealtime());
        gameTimer = new CountDownTimer(remaining, 1000L) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) ((millisUntilFinished + 999L) / 1000L);
                updateTimerText();
            }

            @Override
            public void onFinish() {
                finishGame();
            }
        }.start();
    }

    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning || SystemClock.elapsedRealtime() >= deadline) {
                    return;
                }
                hideMole();
                showMole(random.nextInt(moles.size()));
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    private void stopMoleLoop() {
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
            moleRunnable = null;
        }
    }

    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex >= 0) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = -1;
        }
    }

    private void onMoleClicked(Mole mole) {
        if (!isGameRunning || SystemClock.elapsedRealtime() >= deadline
                || mole.getIndex() != currentMoleIndex || !mole.isVisible()) {
            return;
        }
        currentScore++;
        hideMole(); // Prevent repeated taps from scoring on the same mole.
        updateScoreText();
    }

    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_format, currentScore));
    }

    private void updateTimerText() {
        timerTextView.setText(context.getString(R.string.time_format, timeRemaining));
    }

    private void finishGame() {
        if (!isGameRunning) {
            return;
        }
        timeRemaining = 0;
        updateTimerText();
        stopGame();

        Intent intent = new Intent(context, PlayerActivity.class);
        intent.putExtra(PlayerActivity.EXTRA_SCORE, currentScore);
        context.startActivity(intent);
        // Do not return to a game that has already finished.
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }

    public boolean isRunning() {
        return isGameRunning;
    }

    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();
        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
        hideMole();
    }
}
