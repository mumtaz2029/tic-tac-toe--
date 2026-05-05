package com.ikram.tictactoe.service;

import com.ikram.tictactoe.model.GameState;
import com.ikram.tictactoe.model.GameStatus;
import com.ikram.tictactoe.model.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TicTacToeServiceTest {

    @Test
    void startsWithEmptyBoardAndPlayerX() {
        TicTacToeService service = new TicTacToeService();

        GameState state = service.getState();

        assertEquals(Player.X, state.getCurrentPlayer());
        assertEquals(GameStatus.IN_PROGRESS, state.getStatus());
        assertEquals(9, state.getBoard().size());
    }

    @Test
    void switchesPlayerAfterValidMove() {
        TicTacToeService service = new TicTacToeService();

        GameState state = service.play(Player.X, 0);

        assertEquals("X", state.getBoard().get(0));
        assertEquals(Player.O, state.getCurrentPlayer());
    }

    @Test
    void detectsTopRowWinForPlayerX() {
        TicTacToeService service = new TicTacToeService();

        service.play(Player.X, 0);
        service.play(Player.O, 3);
        service.play(Player.X, 1);
        service.play(Player.O, 4);
        GameState state = service.play(Player.X, 2);

        assertEquals(GameStatus.X_WON, state.getStatus());
        assertEquals(Player.X, state.getWinner());
    }

    @Test
    void detectsDiagonalWinForPlayerO() {
        TicTacToeService service = new TicTacToeService();

        service.play(Player.X, 1);
        service.play(Player.O, 0);
        service.play(Player.X, 2);
        service.play(Player.O, 4);
        service.play(Player.X, 3);
        GameState state = service.play(Player.O, 8);

        assertEquals(GameStatus.O_WON, state.getStatus());
        assertEquals(Player.O, state.getWinner());
    }

    @Test
    void detectsDraw() {
        TicTacToeService service = new TicTacToeService();

        service.play(Player.X, 0);
        service.play(Player.O, 1);
        service.play(Player.X, 2);
        service.play(Player.O, 4);
        service.play(Player.X, 3);
        service.play(Player.O, 5);
        service.play(Player.X, 7);
        service.play(Player.O, 6);
        GameState state = service.play(Player.X, 8);

        assertEquals(GameStatus.DRAW, state.getStatus());
    }

    @Test
    void rejectsMoveInOccupiedCell() {
        TicTacToeService service = new TicTacToeService();

        service.play(Player.X, 0);

        assertThrows(IllegalArgumentException.class, () -> service.play(Player.O, 0));
    }

    @Test
    void rejectsMoveByWrongPlayer() {
        TicTacToeService service = new TicTacToeService();

        assertThrows(IllegalArgumentException.class, () -> service.play(Player.O, 0));
    }
}
