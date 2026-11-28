package org.example.repository;

import org.example.model.Task;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {


    void save(Task task);

    Optional<Task> findById(int id);

    List<Task> findAll();

    boolean deleteById(int id);

    boolean existsById(int id);

}
