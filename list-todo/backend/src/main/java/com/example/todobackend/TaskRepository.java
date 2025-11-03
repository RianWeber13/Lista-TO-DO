package com.example.todobackend;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // O Spring Data JPA fornece 'findAll()' (Task::all) e 'save()' (Task::create)
}