package com.localforge.ten;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GlobalErrorHandlerTest {
    private final GlobalErrorHandler handler = new GlobalErrorHandler();
    @Test void mapsMissingItemsToNotFound() {
        var result = handler.notFound(new TaskNotFoundException("42"));
        assertEquals(404, result.getStatus());
        assertTrue(result.getDetail().contains("42"));
    }
    @Test void mapsInvalidInputToBadRequest() {
        assertEquals(400, handler.invalidInput(new IllegalArgumentException("bad input")).getStatus());
    }
}
