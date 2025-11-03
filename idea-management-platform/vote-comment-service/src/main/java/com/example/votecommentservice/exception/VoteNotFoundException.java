package com.example.votecommentservice.exception;

public class VoteNotFoundException extends RuntimeException {

    public VoteNotFoundException(String message) {
        super(message);
    }
}
