package com.example;

public class RosszSzamException extends RuntimeException {
    // Örökítés
    public RosszSzamException() {
        super("Hiba! Rossz szám!");
    }
}
