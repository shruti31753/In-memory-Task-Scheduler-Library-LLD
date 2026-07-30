package com.example.taskscheduler.exception;

public class SchedulerStoppedException extends RuntimeException {

    public SchedulerStoppedException(String message) {
        super(message);
    }
}