package org.example.ui;

import org.example.model.TaskPriority;
import org.example.service.TaskService;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;
import java.time.format.DateTimeParseException;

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


         String name = readName();
         String description = readDescription();
         TaskPriority priority = readPriority();
         LocalDate dueDate = readDueDate();

         try{

             taskService.createTask(
                     name,
                     description,
                     priority,
                     dueDate
             );
             System.out.println("Task created successfully!");

         }catch (IllegalArgumentException e) {
             System.out.println("Error: " + e.getMessage());
         }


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


    private TaskPriority readPriority() {
        while (true) {

            System.out.print(
                    "Enter priority (LOW/MEDIUM/HIGH): "
            );

            String input = scanner.nextLine();

            input = input.trim();

            input = input.toUpperCase(Locale.ROOT);



            try{

                return TaskPriority.valueOf(input);


            } catch (IllegalArgumentException e) {
                System.out.println(
                        "Invalid priority! Please try again."
                );
            }

        }
    }


    private LocalDate readDueDate() {
        while (true) {

            System.out.print(
                    "Enter due date (yyyy-MM-dd) or press Enter to skip: "
            );

            String input = scanner.nextLine().trim();

            if(input.isBlank()){
                return null;
            }

            try {
                return LocalDate.parse(input);

            } catch (DateTimeParseException e) {

                System.out.println(
                        "Invalid date time, please try again."
                );

            }
        }
    }


    private String readName() {
        while (true) {
            System.out.print("Enter task name: ");

            String name = scanner.nextLine().trim();

            if (!name.isBlank()) {
                return name;
            }

            System.out.println("Task name cannot be empty.");
        }
    }

    private String readDescription() {
        System.out.print(
                "Enter description or press Enter to skip: "
        );


        return scanner.nextLine().trim();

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
