package org.example.claude;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

    @Test
    void main_printsHelloWorld() {
        // Arrange
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(out));

        // Act
        App.main(new String[]{});

        // Assert
        System.setOut(originalOut);
        assertEquals("Hello World!" + System.lineSeparator(), out.toString());
    }
}
