package org.example;


import org.example.generator.IdGenerator;
import org.example.generator.SequentialIdGenerator;
import org.example.model.Task;
import org.example.model.TaskPriority;
import org.example.repository.InMemoryTaskRepository;
import org.example.repository.TaskRepository;
import org.example.service.TaskService;
import org.example.service.TaskServiceImpl;
import org.example.ui.ConsoleUI;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        IdGenerator idGenerator =
                new SequentialIdGenerator();

        TaskRepository repository =
                new InMemoryTaskRepository();

        TaskService service =
                new TaskServiceImpl(repository, idGenerator);

        try (Scanner scanner = new Scanner(System.in)) {

            ConsoleUI consoleUI =
                    new ConsoleUI(service, scanner);

            consoleUI.run();
        }
    }
}