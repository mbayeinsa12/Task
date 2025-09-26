package com.example.GestionTaches.service;

import com.example.GestionTaches.model.Task;
import com.example.GestionTaches.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskServiceTest {

    @Mock //Mock veut dire qu'on simule le comportement de cette dépendance
    private TaskRepository taskRepository;

    @InjectMocks//InjectMocks crée une instance de la classe et injecte les dépendances simulées qui sont annotées avec @Mock
    private TaskService taskService;

    @BeforeEach//Avant chaque test on initialise les mocks
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
//test de creation de tâche
    @Test
    void testCreateTask() {
        Task task = new Task("Titre", "Description");
        when(taskRepository.save(any(Task.class))).thenReturn(task);
        Task created = taskService.createTask(task);
        assertEquals("Titre", created.getTitle());
        assertEquals("Description", created.getDescription());
    }
//test de récupération de toutes les tâches
    @Test
    void testGetAllTasks() {
        List<Task> tasks = Arrays.asList(
                new Task("T1", "D1"),
                new Task("T2", "D2")
        );
        when(taskRepository.findAll()).thenReturn(tasks);
        List<Task> result = taskService.getAllTasks();
        assertEquals(2, result.size());
    }
//test de suppression de tâche
    @Test
    void testDeleteTask() {
        Long id = 1L;
        doNothing().when(taskRepository).deleteById(id);
        assertDoesNotThrow(() -> taskService.deleteTask(id));
        verify(taskRepository, times(1)).deleteById(id);
    }
}
