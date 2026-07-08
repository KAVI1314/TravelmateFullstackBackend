package com.example.TravelMate.exception;

public class GuideNotFoundException extends RuntimeException {
    public GuideNotFoundException(String errorMsg){
        super(errorMsg);
    }
}
