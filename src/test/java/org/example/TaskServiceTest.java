package org.example;

import org.example.generator.SequentialIdGenerator;
import org.example.model.Task;
import org.example.model.TaskPriority;
import org.example.repository.InMemoryTaskRepository;
import org.example.repository.TaskRepository;
import org.example.service.TaskService;
import org.example.service.TaskServiceImpl;

public class TaskServiceTest {

    private static void check(
            boolean condition,
            String message
    ) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void testCreateTask() {

        // Arrange
        TaskRepository repository =
                new InMemoryTaskRepository();

        TaskService service =
                new TaskServiceImpl(
                        repository,
                        new SequentialIdGenerator()
                );

        // Act
        Task task = service.createTask(
                "Learn Java",
                "Testing",
                TaskPriority.HIGH,
                null
        );

        // Assert
        check(task.getId() == 1,
                "Invalid generated ID");

        check(repository.existsById(1),
                "Task was not saved");

        check(service.getAllTasks().size() == 1,
                "Invalid task count");

        System.out.println("testCreateTask: PASSED");
    }
}