package com.example.todobackend;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.Instant;
import java.time.LocalDate;

@Data // Anotação do Lombok para getters/setters/etc.
@NoArgsConstructor
@Entity
@Table(name = "tasks") // Define o nome da tabela
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Campos baseados no seu 'Task.php'
    private String title;
    private String description;
    private boolean completed = false; 

    Column(name = "task_datetime")
    private Instant taskDatetime;

    // Equivalente a $table->timestamps()
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Instant updatedAt;
    
    // Construtor usado pelo Controller
    public Task(String title, Instant taskDatetime) {
        this.title = title;
        this.taskDate = taskDate;
    }
}