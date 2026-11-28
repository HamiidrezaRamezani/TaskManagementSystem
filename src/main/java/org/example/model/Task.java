package org.example.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Task {


    private final int id;
    private String name;
    private String description;
    private TaskPriority priority;
    private TaskStatus status;
    private final LocalDateTime createdAt;
    private LocalDate dueDate;


    public Task(int id, String name, String description, TaskPriority priority, LocalDate dueDate) {
        validateId(id);
        validateName(name);
        validatePriority(priority);
        validateDueDate(dueDate);
        this.id = id;
        this.description = description;
        this.priority = priority;
        this.status = TaskStatus.TODO;
        this.name = name;
        this.createdAt = LocalDateTime.now();
        this.dueDate = dueDate;
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        validateName(name);
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public void setPriority(TaskPriority priority) {
        validatePriority(priority);
        this.priority = priority;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        validateDueDate(dueDate);
        this.dueDate = dueDate;
    }


    public void start() {
        if (status != TaskStatus.TODO) {
            throw new IllegalStateException(
                    "Only TODO tasks can be started"
            );
        }

        this.status = TaskStatus.IN_PROGRESS;
    }


    public void complete() {
        if (status != TaskStatus.IN_PROGRESS) {
            throw new IllegalStateException(
                    "Only IN_PROGRESS tasks can be completed"
            );
        }
        this.status = TaskStatus.COMPLETED;
    }

    public void reopen() {
        if (status != TaskStatus.COMPLETED) {
            throw new IllegalStateException(
                    "Only COMPLETED tasks can be reopened"
            );
        }

        this.status = TaskStatus.TODO;
    }


    public boolean isOverdue() {
        return dueDate != null
                && dueDate.isBefore(LocalDate.now())
                && status != TaskStatus.COMPLETED;
    }


    private static void validateId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Task ID must be greater than zero"
            );
        }
    }

    private static void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "You should enter a name"
            );
        }
    }

    private static void validatePriority(TaskPriority priority) {
        if (priority == null) {
            throw new IllegalArgumentException(
                    "Priority cannot be null"
            );
        }
    }

    private static void validateDueDate(LocalDate dueDate) {
        if (dueDate != null &&
                dueDate.isBefore(LocalDate.now())) {

            throw new IllegalArgumentException(
                    "Due date cannot be in the past"
            );
        }
    }


    public void updateDetails(
            String name,
            String description,
            TaskPriority priority,
            LocalDate dueDate
    ) {
        validateName(name);
        validatePriority(priority);
        validateDueDate(dueDate);

        this.name = name;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
    }


    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null) {
            return false;
        }

        if (getClass() != obj.getClass()) {
            return false;
        }
        Task other = (Task) obj;

        return this.id == other.id;
    }


    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", priority=" + priority +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", dueDate=" + dueDate +
                '}';
    }

}
