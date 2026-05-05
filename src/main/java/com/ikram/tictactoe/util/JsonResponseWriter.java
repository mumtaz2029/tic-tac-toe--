package com.ikram.tictactoe.util;

import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

public final class JsonResponseWriter {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private JsonResponseWriter() {
    }

    public static void write(HttpServletResponse response, int statusCode, Object body) throws IOException {
        response.setStatus(statusCode);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        OBJECT_MAPPER.writeValue(response.getWriter(), body);
    }

    public static void writeError(HttpServletResponse response, int statusCode, String message) throws IOException {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("error", message);
        write(response, statusCode, body);
    }
}
