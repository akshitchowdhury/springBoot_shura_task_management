package com.example.management.task.controller;


import com.example.management.task.dto.TaskDto;
import com.example.management.task.model.Task;
import com.example.management.task.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Combines @Controller and @ResponseBody
@RequestMapping("/api/tasks") // Base U
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @GetMapping
    public List<TaskDto> getAllBooks() {
        return taskService.getAllTasks() ;
    }

    @PostMapping("/newTask")

    public ResponseEntity<TaskDto> createNEwTask(@Valid @RequestBody TaskDto taskDto){
        TaskDto savedTask = taskService.saveNEwTask(taskDto);

        // Return the saved task with 201 Created status
        return new ResponseEntity<>(savedTask, HttpStatus.CREATED);
    }



    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestParam String status) {
        try {
            TaskDto updatedTask = taskService.updateTaskStatus(id, status);
            return ResponseEntity.ok(updatedTask);
        } catch (IllegalArgumentException e) {
            // Return the error message if the guard blocks the move
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}
