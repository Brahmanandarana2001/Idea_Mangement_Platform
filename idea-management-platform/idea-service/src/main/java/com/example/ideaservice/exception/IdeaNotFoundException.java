package com.example.ideaservice.exception;

public class IdeaNotFoundException extends RuntimeException {

    public IdeaNotFoundException(String message) {
        super(message);
    }
}
