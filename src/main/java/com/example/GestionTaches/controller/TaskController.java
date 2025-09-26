package com.example.GestionTaches.controller;

import com.example.GestionTaches.model.Task;
import com.example.GestionTaches.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController//indique que cette classe est un contrôleur REST
@RequestMapping("/api/tasks")//indique que toutes les méthodes de ce contrôleur répondront aux requêtes commençant par /api/tasks
public class TaskController {
//un objet qui n'a pas de valeur et commence a l'utiliser q'est ce qui va se passer ?
    @Autowired//veut dire que Spring va injecter une instance de TaskService ici
    private TaskService taskService;

//Récupération de toutes les tâches
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

//Création d'une nouvelle tâche
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task created = taskService.createTask(task);
        return ResponseEntity.ok(created);
    }
//Suppression d'une tâche par son ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
