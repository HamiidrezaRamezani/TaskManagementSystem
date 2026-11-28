package org.example.ui;

import org.example.service.TaskService;

import java.util.Objects;
import java.util.Scanner;

public class ConsoleUI {

    private final TaskService taskService;
    private final Scanner scanner;

    public ConsoleUI(
            TaskService taskService,
            Scanner scanner
    ) {
        this.taskService = Objects.requireNonNull(
                taskService,
                "TaskService cannot be null"
        );

        this.scanner = Objects.requireNonNull(
                scanner,
                "Scanner cannot be null"
        );
    }

    public void run(){
        boolean running = true;
        while (running){
            printMenu();
            if (!scanner.hasNextLine()) {
                break;
            }
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> handleCreateTask();
                case "2" -> handleShowAllTasks();
                case "3" -> handleFindTask();
                case "4" -> handleUpdateTask();
                case "5" -> handleDeleteTask();
                case "6" -> handleStartTask();
                case "7" -> handleCompleteTask();
                case "8" -> handleReopenTask();
                case "0" -> {
                    running = false;
                    System.out.println("Goodbye!");
                }

                default -> System.out.println("Invalid option");
            }
        }
    }

    private void handleCreateTask() {
        System.out.println("Create Task selected");
    }

    private void handleShowAllTasks() {
        System.out.println("Show All Tasks selected");
    }

    private void handleFindTask() {
        System.out.println("Find Task selected");
    }

    private void handleUpdateTask() {
        System.out.println("Update Task selected");
    }

    private void handleDeleteTask() {
        System.out.println("Delete Task selected");
    }

    private void handleStartTask() {
        System.out.println("Start Task selected");
    }

    private void handleCompleteTask() {
        System.out.println("Complete Task selected");
    }

    private void handleReopenTask() {
        System.out.println("Reopen Task selected");
    }

    private void printMenu() {

        System.out.println("""
            ====================================
                  TASK MANAGEMENT SYSTEM
            ====================================

            [1] Create Task
            [2] Show All Tasks
            [3] Find Task
            [4] Update Task
            [5] Delete Task
            [6] Start Task
            [7] Complete Task
            [8] Reopen Task

            [0] Exit

            ====================================
            """);

        System.out.print("Select an option: ");
    }

}
