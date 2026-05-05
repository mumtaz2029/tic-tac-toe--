package com.ikram.tictactoe.service;

import com.ikram.tictactoe.model.GameState;
import com.ikram.tictactoe.model.GameStatus;
import com.ikram.tictactoe.model.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TicTacToeService {
    public static final String CONTEXT_ATTRIBUTE = "ticTacToeService";
    private static final Logger LOGGER = LoggerFactory.getLogger(TicTacToeService.class);
    private static final int BOARD_SIZE = 9;
    private static final String EMPTY_CELL = "";
    private static final List<int[]> WINNING_LINES = Collections.unmodifiableList(Arrays.asList(
            new int[]{0, 1, 2},
            new int[]{3, 4, 5},
            new int[]{6, 7, 8},
            new int[]{0, 3, 6},
            new int[]{1, 4, 7},
            new int[]{2, 5, 8},
            new int[]{0, 4, 8},
            new int[]{2, 4, 6}
    ));

    private final List<String> board = new ArrayList<>(Collections.nCopies(BOARD_SIZE, EMPTY_CELL));
    private Player currentPlayer = Player.X;
    private GameStatus status = GameStatus.IN_PROGRESS;
    private Player winner;

    public TicTacToeService() {
        LOGGER.info("New tic tac toe game started");
    }

    public static TicTacToeService from(ServletContext servletContext) {
        Object service = servletContext.getAttribute(CONTEXT_ATTRIBUTE);
        if (service instanceof TicTacToeService) {
            return (TicTacToeService) service;
        }
        throw new IllegalStateException("TicTacToeService is not initialized");
    }

    public synchronized GameState play(Player player, int position) {
        validateMove(player, position);
        board.set(position, player.name());
        LOGGER.info("Player {} moved at position {}", player, position);

        updateGameStatus(player);
        if (status == GameStatus.IN_PROGRESS) {
            currentPlayer = currentPlayer.next();
        }

        return getState();
    }

    public synchronized GameState getState() {
        return new GameState(board, currentPlayer, status, winner, createMessage());
    }

    public synchronized GameState reset() {
        Collections.fill(board, EMPTY_CELL);
        currentPlayer = Player.X;
        status = GameStatus.IN_PROGRESS;
        winner = null;
        LOGGER.info("Game reset");
        return getState();
    }

    private void validateMove(Player player, int position) {
        if (status != GameStatus.IN_PROGRESS) {
            throw new IllegalArgumentException("Game is already finished. Start a new game to continue.");
        }
        if (player != currentPlayer) {
            throw new IllegalArgumentException("It is " + currentPlayer + "'s turn");
        }
        if (position < 0 || position >= BOARD_SIZE) {
            throw new IllegalArgumentException("Position must be between 0 and 8");
        }
        if (!EMPTY_CELL.equals(board.get(position))) {
            throw new IllegalArgumentException("Position is already occupied");
        }
    }

    private void updateGameStatus(Player player) {
        if (hasWinningLine(player)) {
            winner = player;
            status = player == Player.X ? GameStatus.X_WON : GameStatus.O_WON;
            LOGGER.info("Player {} won the game", player);
            return;
        }

        if (board.stream().noneMatch(EMPTY_CELL::equals)) {
            status = GameStatus.DRAW;
            LOGGER.info("Game ended in a draw");
        }
    }

    private boolean hasWinningLine(Player player) {
        String mark = player.name();
        return WINNING_LINES.stream().anyMatch(line ->
                mark.equals(board.get(line[0]))
                        && mark.equals(board.get(line[1]))
                        && mark.equals(board.get(line[2]))
        );
    }

    private String createMessage() {
        if (status == GameStatus.DRAW) {
            return "Game ended in a draw";
        }
        if (winner != null) {
            return "Player " + winner + " won";
        }
        return "Player " + currentPlayer + "'s turn";
    }
}
