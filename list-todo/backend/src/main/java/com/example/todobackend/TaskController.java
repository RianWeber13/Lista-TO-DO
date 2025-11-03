package com.example.todobackend;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks") // Equivalente a Route::apiResource('tasks', ...)
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    /**
     * Substitui a função index() do TaskController.php
     */
    @GetMapping
    public List<Task> getAllTasks() {
        // Equivalente a "return Task::all();"
        return taskRepository.findAll();
    }

    /**
     * Substitui a função store() do TaskController.php
     */
    @PostMapping
    public ResponseEntity<Task> createTask(@Valid @RequestBody TaskRequestDTO taskDTO) {
        // A validação é feita pelo @Valid
        
       Task task = new Task(taskDTO.getTitle(), taskDTO.getTaskDatetime());

        // Equivalente a "$task = Task::create($validatedData);"
        Task savedTask = taskRepository.save(task);

        // Equivalente a "return response()->json($task, 201);"
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTask);
    }
}