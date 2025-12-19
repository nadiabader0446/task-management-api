package com.example.task.exception;

public class TaskNotFound extends RuntimeException{
    public TaskNotFound(String message) {
        super(message);
    }

    public TaskNotFound(String message, Throwable cause) {
        super(message, cause);
    }

    public TaskNotFound(Throwable cause) {
        super(cause);
    }
}
