package com.duva.todo.service;

import com.duva.todo.entity.Task;
import com.duva.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
  Service layer responsible for handling business logic
  related to Task operations.

  It acts as an intermediary between the Controller
  and the Repository layers.
 */
@Service
public class TaskService {

    private final TaskRepository taskRepository;

    // Constructor injection (best practice)
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Create a new task
    public Task createTask(Task task) {
        task.setCompleted(false); // business rule
        return taskRepository.save(task);
    }

    // Retrieve all tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
    // Retrieve task by id
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    // Update task
    public Task updateTask(Long id, Task updatedTask) {
        Task existingTask = getTaskById(id);

        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setCompleted(updatedTask.isCompleted());

        return taskRepository.save(existingTask);
    }

    // Delete task
    public void deleteTask(Long id) {
        Task existingTask = getTaskById(id);
        taskRepository.delete(existingTask);
    }
}
