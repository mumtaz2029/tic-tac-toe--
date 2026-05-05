package com.ikram.tictactoe.controller;

import com.ikram.tictactoe.model.HealthResponse;
import com.ikram.tictactoe.util.JsonResponseWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class HealthServlet extends HttpServlet {
    private static final String APPLICATION_NAME = "tic-tac-toe";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        JsonResponseWriter.write(response, HttpServletResponse.SC_OK, new HealthResponse("UP", APPLICATION_NAME));
    }
}
