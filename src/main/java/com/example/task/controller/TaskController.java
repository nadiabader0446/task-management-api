package com.example.task.controller;

import com.example.task.dto.TaskRequestDTO;
import com.example.task.dto.TaskResponseDTO;
import com.example.task.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TaskController {
    @Autowired
    TaskService taskService;
    @PostMapping("/tasks")
    public TaskResponseDTO createTask(@Valid @RequestBody TaskRequestDTO taskRequestDTO){
        return taskService.createTask(taskRequestDTO);
    }

    @GetMapping("/tasks")
    public List<TaskResponseDTO> getAll(){
        return taskService.getAllTasks();
    }
    @GetMapping("/tasks/{id}")
    public TaskResponseDTO findById(@PathVariable int id){
        return taskService.getById(id);
    }
    @DeleteMapping("/tasks/{id}")
    public String deleteTask(@PathVariable int id){
        return taskService.deleteTask(id);
    }

    @GetMapping("/tasks/search")
    public List<TaskResponseDTO> searchByKeyword(@RequestParam String keyword){
        return taskService.search(keyword);
    }
    @GetMapping("tasks/filter")
    public List<TaskResponseDTO> filterByStatus(@RequestParam String status){
        return taskService.findByStatus(status);
    }

    @PutMapping("/tasks/{id}")
    public TaskResponseDTO update(@RequestBody TaskRequestDTO taskRequestDTO, @PathVariable int id){
        return taskService.update(taskRequestDTO, id);
    }


}
