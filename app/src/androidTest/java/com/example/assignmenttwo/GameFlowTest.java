package com.example.assignmenttwo;

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static org.junit.Assert.assertEquals;

@RunWith(AndroidJUnit4.class)
public class GameFlowTest {
    @Test
    public void mainMenuOpensGameAndBackReturnsToMenu() {
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            onView(withId(R.id.btn_play)).perform(click());
            onView(withId(R.id.tv_score_text)).check(matches(withText("Score: 0")));
            pressBack();
            onView(withId(R.id.btn_play)).check(matches(isDisplayed()));
            onView(withId(R.id.btn_leaderboard)).perform(click());
            onView(withId(R.id.leaderboard)).check(matches(isDisplayed()));
            pressBack();
            onView(withId(R.id.main)).check(matches(isDisplayed()));
        }
    }

    @Test
    public void finalScoreIsPassedToPlayerPage() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        Intent intent = new Intent(context, PlayerActivity.class);
        intent.putExtra(PlayerActivity.EXTRA_SCORE, 12);
        try (ActivityScenario<PlayerActivity> scenario = ActivityScenario.launch(intent)) {
            scenario.onActivity(activity -> {
                TextView score = activity.findViewById(R.id.tv_playerscore);
                assertEquals("Score: 12", score.getText().toString());
            });
        }
    }
}
