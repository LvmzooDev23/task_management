package com.example.task_management.services;

import com.example.task_management.entities.Task;

import java.util.List;

public interface TaskService {
    Task create(Task task);
    List<Task> getAllTask();
    Task getTaskById(Long id);
    Task getTaskByTitre(String titre);
    Task updateTaskById(Long id);
    Task updateTaskByTitre(String titre);
    void deleteTaskById(Long id);
    void deleteTaskByTitre(String titre);
    Task activateTask(Long id);
    Task desactivateTask(Long id);
}
