package com.example.springworkshop.service;

import com.example.springworkshop.dto.TaskDTO;
import com.example.springworkshop.entity.Task;
import com.example.springworkshop.exception.TaskNotFoundException;
import com.example.springworkshop.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TaskTransactionalService {

    private final TaskRepository taskRepository;

    public TaskTransactionalService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional
    public TaskDTO touchTaskWithinTransaction(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + taskId));

        return new TaskDTO(
                task.getTitle(),
                task.getDescription(),
                task.isCompleted()
        );
    }
}
