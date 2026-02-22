package com.example.management.task.service;


import com.example.management.task.dto.TaskDto;
import com.example.management.task.model.Task;
import com.example.management.task.repository.TaskRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskService {


    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

//    @PostConstruct
    public void seedDatabase() {
        System.out.println("🌱 Bean Lifecycle: TaskService is initialized. Seeding data...");
        taskRepository.save(new Task(null, "Meeting", "Organise meeting", "Not Yet Started", 1 , LocalDate.now(), false));
        taskRepository.save(new Task(null, "POC", " POC  Demo", "Ongoing", 3 , LocalDate.now().plusDays(2), true));
        taskRepository.save(new Task(null, "Audit", " Conduct Audit", "Started", 5 , LocalDate.now().plusDays(5), false));

    }

public List<TaskDto> getAllTasks(){
    return taskRepository.findAll().stream().map(this::convertToDTO).toList();
}

public TaskDto updateTaskStatus(Long id, String newStatus){

Task task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));

    String currentStatus = task.getStatus();

    // 2. The Guard Logic
    if (currentStatus.equalsIgnoreCase("Not Yet Started") && newStatus.equalsIgnoreCase("DONE")) {
        // We block the move!
        throw new IllegalArgumentException("❌ Illegal Move: You must move a task to 'IN_PROGRESS' before 'DONE'.");
    }

    // 3. If valid, update and save
    task.setStatus(newStatus.toUpperCase());
    Task updatedTask = taskRepository.save(task);

    // 4. Return the updated DTO
    return convertToDTO(updatedTask);

}


public TaskDto saveNEwTask(TaskDto taskDto){

        Task task = new Task();

        task.setTitle(taskDto.getTitle());
        task.setDescription(taskDto.getDescription());
    task.setPriority(taskDto.getPriority()); // User sends 1-5

    // 2. Business Logic: Set defaults for new tasks
    task.setStatus("TO_DO");
    task.setCreatedAt(LocalDate.now());

    // 3. Save to PostgreSQL
    Task savedTask = taskRepository.save(task);

    return  convertToDTO(savedTask);
}

    private TaskDto convertToDTO(Task task) {
        TaskDto dto = new TaskDto();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());


        // Inside convertToDTO
        if (task.getPriority() == null) {
            dto.setPriorityLabel("NOT SPECIFIED");
        } else if (task.getPriority() == 1) {
            dto.setPriorityLabel("LOW PRIORITY");
        } else if (task.getPriority() > 1 && task.getPriority() < 5) {
            dto.setPriorityLabel("MEDIUM");
        } else {
            // This covers 5 and anything higher
            dto.setPriorityLabel("URGENT");
        }
        return dto;
    }


}
