package com.example.assignmenttwo;

import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class LeaderboardTest {
    @Test
    public void keepsTheFiveHighestScoresAndReturnsASeparateList() {
        Leaderboard board = Leaderboard.getInstance();
        assertSame(board, Leaderboard.getInstance());

        int[] scores = {3, 11, 2, 6, 18, 9, 5, 11};
        for (int i = 0; i < scores.length; i++) {
            board.updateLeaderboard(new Player("Player " + i, null, scores[i]));
        }

        ArrayList<Player> result = board.getLeaderboard();
        int[] expected = {18, 11, 11, 9, 6};
        assertEquals(expected.length, result.size());
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], result.get(i).getPlayerScore());
        }
        result.clear();
        assertEquals(5, board.getLeaderboard().size());
    }

    @Test
    public void playerStoresNameAndScore() {
        Player player = new Player("Sam", null, 7);
        assertEquals("Sam", player.getPlayerName());
        assertEquals(7, player.getPlayerScore());
        assertNull(player.getPlayerAvatar());
    }
}
