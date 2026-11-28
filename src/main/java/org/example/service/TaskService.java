package org.example.service;

import org.example.model.Task;
import org.example.model.TaskPriority;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TaskService {

    Task createTask(
            String name,
            String description,
            TaskPriority priority,
            LocalDate dueDate
    );


    List<Task> getAllTasks();

    Optional<Task> findTaskById(int id);

    boolean deleteTask(int id);

    boolean updateTask(
            int id,
            String name,
            String description,
            TaskPriority priority,
            LocalDate dueDate
    );
}
