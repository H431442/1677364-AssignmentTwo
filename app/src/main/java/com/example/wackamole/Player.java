package com.example.wackamole;

import android.graphics.drawable.Drawable;

/**
 * Immutable value object describing one finished player and their score.
 * Corresponds to the Player class in Appendix D (UML Class Diagram).
 */
public class Player {
    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;

    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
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
}
