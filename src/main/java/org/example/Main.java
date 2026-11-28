package org.example;


import org.example.generator.IdGenerator;
import org.example.generator.SequentialIdGenerator;
import org.example.model.Task;
import org.example.model.TaskPriority;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {


        IdGenerator generator1 = new SequentialIdGenerator();

        Task task1 = new Task(
                1, "Java", "",
                TaskPriority.HIGH, null
        );

        Task task2 = new Task(
                1, "Kotlin", "",
                TaskPriority.LOW, null
        );

        Task task3 = new Task(
                2, "Python", "",
                TaskPriority.MEDIUM, null
        );

        Set<Task> tasks = new HashSet<>();

        tasks.add(task1);

        task1.setName("Advanced Java");
        task1.setPriority(TaskPriority.LOW);

        System.out.println(tasks.contains(task1));
        System.out.println(tasks.contains(task2));

    }
}
