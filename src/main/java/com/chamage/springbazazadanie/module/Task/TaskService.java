package com.chamage.springbazazadanie.module.Task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public List<Task> searchTasks(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return getAllTasks();
        }
        return taskRepository.findByTitleContainingIgnoreCase(searchTerm);
    }

    public List<Task> searchTasks(String searchTerm, Boolean onlyNotCompleted) {
        boolean hasSearch = searchTerm != null && !searchTerm.trim().isEmpty();
        boolean filterByCompleted = onlyNotCompleted != null && onlyNotCompleted;

        if (hasSearch && filterByCompleted) {
            return taskRepository.findByTitleContainingIgnoreCaseAndCompleted(searchTerm, false);
        } else if (hasSearch) {
            return taskRepository.findByTitleContainingIgnoreCase(searchTerm);
        } else if (filterByCompleted) {
            return taskRepository.findByCompleted(false);
        } else {
            return getAllTasks();
        }
    }

    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElse(null);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}

