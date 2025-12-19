package com.example.task.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class TaskExceptionHandler {
    @ExceptionHandler
    public ResponseEntity<TaskErrorResponse> taskNotFoundHandler(TaskNotFound taskNotFound){
        TaskErrorResponse taskErrorResponse = new TaskErrorResponse();
        taskErrorResponse.setStatus(HttpStatus.NOT_FOUND.value());
        taskErrorResponse.setMessage(taskNotFound.getMessage());
        taskErrorResponse.setTime(System.currentTimeMillis());
        return new ResponseEntity<>(taskErrorResponse, HttpStatus.NOT_FOUND);
    }

}
