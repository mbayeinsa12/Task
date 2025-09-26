package com.example.GestionTaches.repository;

import com.example.GestionTaches.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
}//

//quelle est le role de extends?
//Le mot-clé "extends" en Java est utilisé pour indiquer qu'une classe hérite d'une autre classe ou qu'une interface hérite d'une autre interface. Dans ce cas, "TaskRepository" hérite de "JpaRepository", ce qui signifie que "TaskRepository" obtient toutes les méthodes et fonctionnalités définies dans "JpaRepository". Cela permet à "TaskRepository" de bénéficier des opérations CRUD (Create, Read, Update, Delete) et d'autres fonctionnalités fournies par Spring Data JPA sans avoir à les implémenter manuellement.
//interface vs class?
//Une interface en Java est une sorte de contrat qui définit un ensemble de méthodes que les classes doivent implémenter. Elle ne contient pas de logique, seulement des signatures de méthodes. Une classe, en revanche, est une structure qui peut contenir des attributs (variables) et des méthodes (logique) pour définir le comportement des objets créés à partir de cette classe.
//Pourquoi utiliser une interface ici?
//L'utilisation d'une interface ici permet de définir un contrat pour les opérations de
