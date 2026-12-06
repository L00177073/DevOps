package com.example;

import java.util.logging.Logger;

public class Multiplication {

    private static final Logger logger =
            Logger.getLogger(Multiplication.class.getName());

    public int multiply(int a, int b) {

        int result = a * b;

        logger.info("Multiplication: " + a + " * " + b + " = " + result);

        return result;
    }
}