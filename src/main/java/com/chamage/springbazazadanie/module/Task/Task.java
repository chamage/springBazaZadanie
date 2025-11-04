package com.chamage.springbazazadanie.module.Task;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "tasks")
@Schema(description = "Task entity representing a to-do item")
public class Task {
    /* Fields */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique identifier of the task", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Title of the task", example = "Complete project documentation", required = true)
    private String title;

    @Column(name = "description")
    @Schema(description = "Detailed description of the task", example = "Write comprehensive documentation for the project")
    private String content;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Due date for the task", example = "2024-12-31")
    private LocalDate dueDate;

    @Schema(description = "Completion status of the task", example = "false")
    private boolean completed;

    /* Constructors */
    public Task() {
    }

    public Task(String title, String content, LocalDate dueDate) {
        this.title = title;
        this.content = content;
        this.dueDate = dueDate;
        this.completed = false;
    }

    /* Getters and Setters */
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

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
