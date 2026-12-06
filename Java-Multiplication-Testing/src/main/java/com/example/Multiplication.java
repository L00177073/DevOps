package com.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.Logger;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;

public class Multiplication {

    private static final Logger logger =
            Logger.getLogger(Multiplication.class.getName());

    static {
        try {
            Files.createDirectories(Path.of("logs"));

            FileHandler handler = new FileHandler("logs/multiplication.log", true);
            handler.setFormatter(new SimpleFormatter());
            logger.addHandler(handler);

        } catch (IOException e) {
            logger.severe("Failed to create log file: " + e.getMessage());
        }
    }

    public int multiply(int a, int b) {
        int result = a * b;
        logger.info("Multiplication: " + a + " * " + b + " = " + result);
        return result;
    }
}