package com.example.task.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;


@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "task")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;


    @NotBlank
    @Size(min = 3, max = 100)
    @Column(name = "title")
    private String title;


    @Size(max = 500)
    @Column(name = "description")
    private String description;


    @NotBlank
    @Pattern(regexp = "^(PENDING|IN_PROGRESS|COMPLETED)$")
    @Column(name = "status")
    private String status;


    @NotNull
    @FutureOrPresent

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;


    //@Setter(AccessLevel.NONE)

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate createdAt;


    //@Setter(AccessLevel.NONE)

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate updatedAt;


    @PrePersist
    void setCreation(){
        this.createdAt = LocalDate.now();
        this.updatedAt = LocalDate.now();
    }
    @PreUpdate
    void setUpdate(){
        this.updatedAt = LocalDate.now();

    }

    public Task(String title, String description, String status, LocalDate dueDate) {
        this.title = title;
        this.description = description;
        this.status = status;
        this.dueDate = dueDate;
    }
}
