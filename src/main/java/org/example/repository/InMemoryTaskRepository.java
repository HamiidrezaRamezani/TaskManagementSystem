package org.example.repository;

import org.example.model.Task;

import java.util.*;

public class InMemoryTaskRepository implements TaskRepository{

    private final Map<Integer, Task> tasks = new HashMap<>();


    @Override
    public void save(Task task) {
        Objects.requireNonNull(task, "Task cannot be null");

        tasks.put(task.getId(), task);
    }

    @Override
    public Optional<Task> findById(int id) {
        return Optional.ofNullable(tasks.get(id));
    }

    @Override
    public List<Task> findAll() {
        return List.copyOf(tasks.values());
    }

    @Override
    public boolean deleteById(int id) {
        return tasks.remove(id) != null;
    }

    @Override
    public boolean existsById(int id) {
        return tasks.containsKey(id);
    }
}
