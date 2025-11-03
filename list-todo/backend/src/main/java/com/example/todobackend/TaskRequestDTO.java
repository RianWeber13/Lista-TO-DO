package com.example.todobackend;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDate;

@Data
public class TaskRequestDTO {

    // Validação baseada no TaskController.php:
    // 'title' => 'required|string|max:255'
    @NotBlank
    @Size(max = 255)
    private String title;

    // 'task_date' => 'required|date'
    @NotNull
    private Instant taskDatetime;
}