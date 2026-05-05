package com.ikram.tictactoe.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ikram.tictactoe.model.GameState;
import com.ikram.tictactoe.model.MoveRequest;
import com.ikram.tictactoe.model.Player;
import com.ikram.tictactoe.service.TicTacToeService;
import com.ikram.tictactoe.util.JsonResponseWriter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class PlayServlet extends HttpServlet {
    private static final Logger LOGGER = LoggerFactory.getLogger(PlayServlet.class);

    private final ObjectMapper objectMapper = new ObjectMapper();
    private TicTacToeService gameService;

    @Override
    public void init() {
        gameService = TicTacToeService.from(getServletContext());
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            MoveRequest moveRequest = objectMapper.readValue(request.getInputStream(), MoveRequest.class);
            Integer position = moveRequest.getPosition();
            if (position == null) {
                throw new IllegalArgumentException("Position is required");
            }
            GameState gameState = gameService.play(Player.fromValue(moveRequest.getPlayer()), position);
            JsonResponseWriter.write(response, HttpServletResponse.SC_OK, gameState);
        } catch (IllegalArgumentException exception) {
            LOGGER.warn("Invalid move request: {}", exception.getMessage());
            JsonResponseWriter.writeError(response, HttpServletResponse.SC_BAD_REQUEST, exception.getMessage());
        } catch (IOException exception) {
            LOGGER.error("Unable to read play request", exception);
            JsonResponseWriter.writeError(response, HttpServletResponse.SC_BAD_REQUEST, "Invalid JSON request body");
        }
    }
}
