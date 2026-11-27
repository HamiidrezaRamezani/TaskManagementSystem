package org.example;

import java.time.LocalDate;
import java.util.*;

public class TaskManager {

    private final IdGenerator idGenerator;


    private final List<Task> tasks = new ArrayList<>();

    public TaskManager(IdGenerator idGenerator) {
        this.idGenerator = Objects.requireNonNull(
                idGenerator,
                "IdGenerator cannot be null"
        );
    }

    private void addTask(Task task) {
        validateTask(task);
        validateUniqueId(task.getId());
        tasks.add(task);
    }

    public List<Task> getAllTasks() {
        return List.copyOf(tasks);
    }


    public Optional<Task> findTaskById(int id) {

        for (Task task : tasks) {
            if (task.getId() == id) {
                return Optional.of(task);
            }
        }

        return Optional.empty();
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
        Iterator<Task> iterator = tasks.iterator();


        while (iterator.hasNext()) {

            Task iteratorTask = iterator.next();
            if (iteratorTask.getId() == id) {
                iterator.remove();
                return true;
            }
        }

        return false;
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
        if (findTaskById(id).isPresent()) {
            throw new IllegalArgumentException(
                    "Task ID already exists"
            );
        }
    }

}
