package com.example.assignmenttwo;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;

public class PlayerActivity extends AppCompatActivity {
    public static final String EXTRA_SCORE = "com.example.assignmenttwo.FINAL_SCORE";
    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;
    private boolean submitted;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScreenInsets.apply(this, R.layout.activity_player, R.id.player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avator);
        finalScore = getIntent().getIntExtra(EXTRA_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_format, finalScore));
        leaderboardInstance = Leaderboard.getInstance();
        leaderboardInstance.initialize(this);
    }

    public void onclickSubmit(View view) {
        if (submitted) {
            return;
        }
        String name = et_playername.getText().toString().trim();
        if (name.isEmpty()) {
            et_playername.setError(getString(R.string.name_required));
            et_playername.requestFocus();
            return;
        }
        int avatarId = selectedAvatar();
        if (avatarId == 0) {
            Toast.makeText(this, R.string.avatar_required, Toast.LENGTH_SHORT).show();
            return;
        }

        submitted = true;
        view.setEnabled(false);
        Drawable avatar = AppCompatResources.getDrawable(this, avatarId);
        leaderboardInstance.updateLeaderboard(new Player(name, avatar, finalScore, avatarId));
        startActivity(new Intent(this, LeaderboardActivity.class));
        finish(); // The back button now returns to MainActivity.
    }

    private int selectedAvatar() {
        int checkedId = rg_avatar.getCheckedRadioButtonId();
        if (checkedId == R.id.rb_grey) return R.drawable.img_grey_mole;
        if (checkedId == R.id.rb_blue) return R.drawable.img_blue_mole;
        if (checkedId == R.id.rb_orange) return R.drawable.img_orange_mole;
        if (checkedId == R.id.rb_green) return R.drawable.img_green_mole;
        if (checkedId == R.id.rb_purple) return R.drawable.img_purple_mole;
        if (checkedId == R.id.rb_pink) return R.drawable.img_pink_mole;
        return 0;
    }
}
