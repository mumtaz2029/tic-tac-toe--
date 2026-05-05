package com.ikram.tictactoe.controller;

import com.ikram.tictactoe.service.TicTacToeService;
import com.ikram.tictactoe.util.JsonResponseWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class StatusServlet extends HttpServlet {
    private TicTacToeService gameService;

    @Override
    public void init() {
        gameService = TicTacToeService.from(getServletContext());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        JsonResponseWriter.write(response, HttpServletResponse.SC_OK, gameService.getState());
    }
}
