package com.example.vosksimple;

public class EndOfAudioException extends RuntimeException{
    public EndOfAudioException(String message) {
        super(message);
    }
}
