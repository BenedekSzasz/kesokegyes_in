package com.example;

public class WrongNumberException extends RuntimeException {
    // Örökítés
    public WrongNumberException(String msg) {
        super(msg);
    }
}
