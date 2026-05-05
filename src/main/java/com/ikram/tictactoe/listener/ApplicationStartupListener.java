package com.ikram.tictactoe.listener;

import com.ikram.tictactoe.service.TicTacToeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

public class ApplicationStartupListener implements ServletContextListener {
    private static final Logger LOGGER = LoggerFactory.getLogger(ApplicationStartupListener.class);

    @Override
    public void contextInitialized(ServletContextEvent event) {
        TicTacToeService gameService = new TicTacToeService();
        event.getServletContext().setAttribute(TicTacToeService.CONTEXT_ATTRIBUTE, gameService);
        LOGGER.info("Tic Tac Toe application started");
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        LOGGER.info("Tic Tac Toe application stopped");
    }
}
