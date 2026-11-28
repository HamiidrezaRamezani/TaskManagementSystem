package org.example.service;

import org.example.generator.IdGenerator;
import org.example.model.Task;
import org.example.model.TaskPriority;
import org.example.repository.TaskRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class TaskServiceImpl implements TaskService{

    private final TaskRepository repository;
    private final IdGenerator idGenerator;

    public TaskServiceImpl(
            TaskRepository repository,
            IdGenerator idGenerator
    ) {
        this.idGenerator = Objects.requireNonNull(
                idGenerator,
                "IdGenerator cannot be null"
        );
        this.repository = Objects.requireNonNull(
                repository,
                "repository cannot be null"
        );
    }


    @Override
    public Task createTask(String name, String description, TaskPriority priority, LocalDate dueDate) {

        int id = idGenerator.generateId();

        if(repository.existsById(id)){
            throw new IllegalArgumentException(
                    "Task ID already exists: " + id
            );
        }

        Task task = new Task(id, name, description, priority, dueDate);

        repository.save(task);
        return task;
    }

    @Override
    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    @Override
    public Optional<Task> findTaskById(int id) {
        return repository.findById(id);
    }

    @Override
    public boolean deleteTask(int id) {
        return repository.deleteById(id);
    }

    @Override
    public boolean updateTask(int id, String name, String description, TaskPriority priority, LocalDate dueDate) {

        Optional<Task> optional = repository.findById(id);

        if (optional.isEmpty()) {
            return false;
        }

        Task task = optional.get();

        task.updateDetails(name, description, priority, dueDate);

        repository.save(task);

        return true;
    }
}
