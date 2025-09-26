package com.example.GestionTaches.controller;

import com.example.GestionTaches.model.Task;
import com.example.GestionTaches.repository.TaskRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest//Pour charger le contexte Spring complet
@AutoConfigureMockMvc//Pour configurer MockMvc automatiquement
class TaskControllerIntegrationTest {

    @Autowired//veut dire que Spring va injecter une instance de MockMvc ici
    private MockMvc mockMvc;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach//Avant chaque test on nettoie la base de données
    void setUp() {
        taskRepository.deleteAll();
    }
//Test de création de tâche via l'API REST
    @Test
    void testCreateTask() throws Exception {
        Task task = new Task("Titre", "Description");
        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(task)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Titre"));
    }
//Test de récupération de toutes les tâches via l'API REST
    @Test
    void testGetAllTasks() throws Exception {
        taskRepository.save(new Task("T1", "D1"));
        taskRepository.save(new Task("T2", "D2"));
        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }
//Test de suppression de tâche via l'API REST
    @Test
    void testDeleteTask() throws Exception {
        Task task = taskRepository.save(new Task("T1", "D1"));
        mockMvc.perform(delete("/api/tasks/" + task.getId()))
                .andExpect(status().isNoContent());
    }
}
