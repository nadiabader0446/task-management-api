package com.example.task.service;

import com.example.task.dto.TaskRequestDTO;
import com.example.task.dto.TaskResponseDTO;
import com.example.task.exception.TaskNotFound;
import com.example.task.model.Task;
import com.example.task.repository.TaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    TaskRepository taskRepository;
    TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }


    @Transactional
    public TaskResponseDTO createTask(TaskRequestDTO taskRequestDTO){
        Task task = taskRequestDTO.toModel();
        taskRepository.save(task);
        return TaskResponseDTO.toDTO(task);
    }

    public List<TaskResponseDTO> getAllTasks(){
        return (taskRepository.findAll().stream().map(task -> TaskResponseDTO.toDTO(task))).toList();
    }

    public TaskResponseDTO getById(int id){
        Optional<Task> result = taskRepository.findById(id);
        if (!result.isPresent())
            throw new TaskNotFound("Task Not Found In Database");
        return TaskResponseDTO.toDTO(result.get());
    }

    /*public Task updateTask(int id, TaskRequestDTO updates){
        Optional<Task> result = taskRepository.findById(id);
        if (!result.isPresent())
            throw new RuntimeException();



    }*/
    @Transactional
    public String deleteTask(int id){
        Optional<Task> result = taskRepository.findById(id);
        if (!result.isPresent())
            throw new TaskNotFound("Task Not Found In Database");
        taskRepository.delete(result.get());
        return "Task Deleted Successfully";
    }

    public List<TaskResponseDTO> search(String keyword){
        return taskRepository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword).stream().map(task -> TaskResponseDTO.toDTO(task)).toList();
    }
    public List<TaskResponseDTO> findByStatus(String status){
        return taskRepository.findByStatus(status).stream().map(task -> TaskResponseDTO.toDTO(task)).toList();
    }

    @Transactional
    public TaskResponseDTO update(TaskRequestDTO taskRequestDTO, int id){
        Optional<Task> result = taskRepository.findById(id);
        if (!result.isPresent())
            throw new TaskNotFound("Task Not Found In Database");
        Task task = result.get();
        if (taskRequestDTO.getDescription() != null)
            task.setDescription(taskRequestDTO.getDescription());
        if (taskRequestDTO.getTitle() != null)
            task.setTitle(taskRequestDTO.getTitle());
        if (taskRequestDTO.getStatus() != null)
            task.setStatus(taskRequestDTO.getStatus());
        if (taskRequestDTO.getDueDate() != null)
            task.setDueDate(taskRequestDTO.getDueDate());
        taskRepository.save(task);
        return TaskResponseDTO.toDTO(task);



    }
}
