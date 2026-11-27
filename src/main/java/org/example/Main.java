package org.example;


import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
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

        System.out.println(task1 == task2);
        System.out.println(task1.equals(task2));
        System.out.println(task1.equals(task3));

        System.out.println(task1.hashCode());
        System.out.println(task2.hashCode());
        System.out.println(task3.hashCode());

        Set<Task> tasks = new HashSet<>();

        System.out.println(tasks.add(task1));
        System.out.println(tasks.add(task2));
        System.out.println(tasks.add(task3));

        System.out.println(tasks.size());

    }
}
