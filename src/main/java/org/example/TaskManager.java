package org.example;

import org.example.generator.IdGenerator;
import org.example.model.Task;
import org.example.model.TaskPriority;

import java.time.LocalDate;
import java.util.*;

public class TaskManager {

    private final IdGenerator idGenerator;


    private final Map<Integer, Task> tasks = new HashMap<>();

    public TaskManager(IdGenerator idGenerator) {
        this.idGenerator = Objects.requireNonNull(
                idGenerator,
                "IdGenerator cannot be null"
        );
    }

    private void addTask(Task task) {
        validateTask(task);
        validateUniqueId(task.getId());
        tasks.put(task.getId(), task);
    }

    public List<Task> getAllTasks() {
        return List.copyOf(tasks.values());
    }


    public Optional<Task> findTaskById(int id) {
        return Optional.ofNullable(tasks.get(id));
    }


    public Task createTask(
            String name,
            String description,
            TaskPriority priority,
            LocalDate dueDate
    ) {
        Task task = new Task(idGenerator.generateId(), name, description, priority, dueDate);

        addTask(task);

        return task;
    }

    public boolean deleteTask(int id) {
        return tasks.remove(id) != null;
    }


    public boolean updateTask(
            int id,
            String name,
            String description,
            TaskPriority priority,
            LocalDate dueDate
    ) {
        Optional<Task> optional = findTaskById(id);

        if (optional.isEmpty()) {
            return false;
        }

        Task task = optional.get();

        task.updateDetails(name, description, priority, dueDate);

        return true;
    }


    private static void validateTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException(
                    "Task cannot be null"
            );
        }
    }

    private void validateUniqueId(int id) {
        if (tasks.containsKey(id)) {
            throw new IllegalArgumentException(
                    "Task ID already exists"
            );
        }
    }

}
