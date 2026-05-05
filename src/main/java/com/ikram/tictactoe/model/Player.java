package com.ikram.tictactoe.model;

import java.util.Locale;

public enum Player {
    X,
    O;

    public Player next() {
        return this == X ? O : X;
    }

    public static Player fromValue(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Player is required");
        }

        try {
            return Player.valueOf(value.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("Player must be X or O", exception);
        }
    }
}
