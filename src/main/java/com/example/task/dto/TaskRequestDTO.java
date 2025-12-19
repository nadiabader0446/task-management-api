package com.example.task.dto;

import com.example.task.model.Task;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
@Getter
@Setter
@Validated
@NoArgsConstructor
public class TaskRequestDTO {
    @NotBlank
    @Size(min = 3, max = 100)
    private String title;


    @Size(max = 500)
    private String description;


    @NotBlank
    @Pattern(regexp = "^(PENDING|IN_PROGRESS|COMPLETED)$")
    private String status;


    @NotNull
    @FutureOrPresent
    private LocalDate dueDate;

    public Task toModel(){
        Task task = new Task(this.title, this.description, this.status, this.dueDate);
        return task;
    }
}
