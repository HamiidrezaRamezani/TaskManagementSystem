package org.example;


import org.example.generator.IdGenerator;
import org.example.generator.SequentialIdGenerator;
import org.example.model.Task;
import org.example.model.TaskPriority;
import org.example.repository.InMemoryTaskRepository;
import org.example.repository.TaskRepository;
import org.example.service.TaskService;
import org.example.service.TaskServiceImpl;

public class Main {
    public static void main(String[] args) {

        IdGenerator idGenerator =
                new SequentialIdGenerator();

        TaskRepository repository =
                new InMemoryTaskRepository();

        TaskService service =
                new TaskServiceImpl(repository, idGenerator);

        Task task = service.createTask(
                "Learn Java",
                "Practice Service Layer",
                TaskPriority.HIGH,
                null
        );

        System.out.println(task);
        System.out.println(service.getAllTasks());

    }
}
