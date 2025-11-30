package com.example.events.exception;

public class CapacityExceededException extends Exception{
    public CapacityExceededException(String message){
        super(message);
    }
}
