package com.ikram.tictactoe.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameState {
    private final List<String> board;
    private final Player currentPlayer;
    private final GameStatus status;
    private final Player winner;
    private final String message;

    public GameState(List<String> board, Player currentPlayer, GameStatus status, Player winner, String message) {
        this.board = Collections.unmodifiableList(new ArrayList<>(board));
        this.currentPlayer = currentPlayer;
        this.status = status;
        this.winner = winner;
        this.message = message;
    }

    public List<String> getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public GameStatus getStatus() {
        return status;
    }

    public Player getWinner() {
        return winner;
    }

    public String getMessage() {
        return message;
    }
}
