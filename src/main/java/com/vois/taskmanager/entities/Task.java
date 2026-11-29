package com.vois.taskmanager.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title cannot be empty")
    private String title;

    private String description;
    private boolean completed;
    private LocalDate deadline;
    private String priority; // HIGH, MEDIUM, LOW
    private String category; // e.g. "Work", "Personal", "Shopping"
    private boolean pinned; // Pin to top

    @Column(length = 2000)
    private String subtasksJson; // JSON array of subtasks [{id, title, completed}]

    private LocalDateTime createdAt;

    public Task() {
        this.createdAt = LocalDateTime.now();
        this.priority = "MEDIUM";
        this.pinned = false;
        this.subtasksJson = "[]";
    }

    public Task(String title, String description, boolean completed, LocalDate deadline, String priority,
            String category, boolean pinned, String subtasksJson) {
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.deadline = deadline;
        this.priority = priority != null ? priority : "MEDIUM";
        this.category = category;
        this.pinned = pinned;
        this.subtasksJson = subtasksJson != null ? subtasksJson : "[]";
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isPinned() {
        return pinned;
    }

    public void setPinned(boolean pinned) {
        this.pinned = pinned;
    }

    public String getSubtasksJson() {
        return subtasksJson;
    }

    public void setSubtasksJson(String subtasksJson) {
        this.subtasksJson = subtasksJson;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
