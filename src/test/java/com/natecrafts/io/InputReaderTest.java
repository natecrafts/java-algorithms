package com.natecrafts.io;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class InputReaderTest {
    private InputStream createInputStream(String input) {
        return new ByteArrayInputStream(input.getBytes(StandardCharsets.US_ASCII));
    }

    @Test
    void shouldParseDoubleValues() {
        InputStream in = createInputStream("-1.2e3 1e+3 0.1");
        InputReader reader = new InputReader(in);
        assertEquals(-1200.0, reader.nextDouble(), 0.0);
        assertEquals(1000.0, reader.nextDouble(), 0.0);
        assertEquals(0.1, reader.nextDouble(), 0.0);
        assertEquals(Integer.parseInt("+12"), 12);
    }
}
