package com.example.task_management.services.impl;

import com.example.task_management.entities.Task;
import com.example.task_management.services.TaskService;

import java.util.List;

public class TaskServiceImpl implements TaskService {
    @Override
    public Task create(Task task) {
        return null;
    }

    @Override
    public List<Task> getAllTask() {
        return List.of();
    }

    @Override
    public Task getTaskById(Long id) {
        return null;
    }

    @Override
    public Task getTaskByTitre(String titre) {
        return null;
    }

    @Override
    public Task updateTaskById(Long id) {
        return null;
    }

    @Override
    public Task updateTaskByTitre(String titre) {
        return null;
    }

    @Override
    public void deleteTaskById(Long id) {

    }

    @Override
    public void deleteTaskByTitre(String titre) {

    }

    @Override
    public Task activateTask(Long id) {
        return null;
    }

    @Override
    public Task desactivateTask(Long id) {
        return null;
    }
}
