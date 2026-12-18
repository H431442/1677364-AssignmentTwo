package com.example.wackamole;

import java.util.ArrayList;

/**
 * Singleton store holding the top five players (design pattern requirement).
 * Keeps the list sorted by descending score and caps it at MAX_LEADERBOARD_SIZE.
 * Corresponds to the Leaderboard class in Appendix D (UML Class Diagram).
 */
public class Leaderboard {
    private static final int MAX_LEADERBOARD_SIZE = 5;
    private static Leaderboard leaderboardInstance;
    private final ArrayList<Player> leaderboard;

    private Leaderboard() {
        this.leaderboard = new ArrayList<>();
    }

    public static synchronized Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /** Insert a finished player and retain only the five highest scores. */
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        leaderboard.sort((p1, p2) -> Integer.compare(p2.getPlayerScore(), p1.getPlayerScore()));
        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}
