package com.example.GestionTaches.service;

import com.example.GestionTaches.model.Task;
import com.example.GestionTaches.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    @Autowired//Injection de dépendance pour utiliser le repository
    private TaskRepository taskRepository;

//Méthodes pour gérer les tâches
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    //Récupérer toutes les tâches
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
//Supprimer une tâche par son ID
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
