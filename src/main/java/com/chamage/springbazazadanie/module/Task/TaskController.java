package com.chamage.springbazazadanie.module.Task;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/tasks")
@Tag(name = "Task Management", description = "Operations for managing tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    /* List all tasks */
    @GetMapping
    @Operation(summary = "List all tasks", description = "Returns task list page with optional search and filter")
    public String listTasks(
            @Parameter(description = "Search term to filter tasks by title")
            @RequestParam(required = false) String search,
            @Parameter(description = "Show only incomplete tasks")
            @RequestParam(required = false) Boolean onlyNotCompleted,
            Model model) {
        List<Task> tasks = taskService.searchTasks(search, onlyNotCompleted);

        model.addAttribute("tasks", tasks);
        model.addAttribute("search", search);
        model.addAttribute("onlyNotCompleted", onlyNotCompleted != null && onlyNotCompleted);

        Task newTask = new Task();
        newTask.setDueDate(LocalDate.now());
        model.addAttribute("newTask", newTask);
        return "tasks/list";
    }

    /* Add a new task */
    @PostMapping("/add")
    @Operation(summary = "Add a new task", description = "Creates a new task and redirects to task list")
    public String addTask(
            @Parameter(description = "Task object to be created")
            @ModelAttribute Task task) {
        taskService.saveTask(task);
        return "redirect:/tasks";
    }

    /* Delete a task */
    @GetMapping("/delete/{id}")
    @Operation(summary = "Delete a task", description = "Deletes a task by ID and redirects to task list")
    public String deleteTask(
            @Parameter(description = "ID of the task to delete")
            @PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }

    /* Toggle task completion */
    @PostMapping("/toggle/{id}")
    @Operation(summary = "Toggle task completion", description = "Toggles the completion status of a task")
    public String toggleTask(
            @Parameter(description = "ID of the task to toggle")
            @PathVariable Long id) {
        Task task = taskService.getTaskById(id);
        if (task != null) {
            task.setCompleted(!task.isCompleted());
            taskService.saveTask(task);
        }
        return "redirect:/tasks";
    }
}

