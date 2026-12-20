package com.example.assignmenttwo;

import android.graphics.drawable.Drawable;

public class Player {
    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;
    private final int avatarResourceId;

    public Player(String name, Drawable avatar, int score) {
        this(name, avatar, score, 0);
    }

    public Player(String name, Drawable avatar, int score, int avatarResourceId) {
        playerName = name;
        playerAvatar = avatar;
        playerScore = score;
        this.avatarResourceId = avatarResourceId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    int getAvatarResourceId() {
        return avatarResourceId;
    }
}
