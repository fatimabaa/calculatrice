package org.example;

public class Calculatrice {
    public Calculatrice() {
    }

    public int addition(int a, int b) {
        return a + b;
    }

    public int subtraction(int a, int b) {
        return a - b;
    }

    public int multiplication(int a, int b) {
        return a * b;
    }
    public int division(int a, int b) {
        if (b == 0) {
            try {
                throw new Exception("la division par zero est imposible.");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return a / b;
    }
}
