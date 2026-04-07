package com.example.springworkshop.service;

import com.example.springworkshop.dto.TaskDTO;
import com.example.springworkshop.entity.Task;
import com.example.springworkshop.exception.TaskNotFoundException;
import com.example.springworkshop.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    // TODO EXERCISE 2: This is a stateful class-level variable in a Singleton service.
    // Multiple threads can modify this concurrently. Remove/refactor this race condition.
    private int itemsProcessed = 0;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public TaskDTO createTask(TaskDTO taskDTO) {
        itemsProcessed++;
        Task entity = toEntity(taskDTO);
        Task saved = taskRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public TaskDTO getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));
        return toDTO(task);
    }

    @Override
    public List<TaskDTO> getAllTasks() {
        itemsProcessed++;
        return taskRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public TaskDTO updateTask(Long id, TaskDTO taskDTO) {
        Task existing = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));

        existing.setTitle(taskDTO.getTitle());
        existing.setDescription(taskDTO.getDescription());
        existing.setCompleted(taskDTO.isCompleted());

        Task updated = taskRepository.save(existing);
        return toDTO(updated);
    }

    @Override
    public void deleteTask(Long id) {
        Task existing = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));
        taskRepository.delete(existing);
    }

    @Override
    public TaskDTO processTaskWithTransactionTrap(Long taskId) {
        // TODO EXERCISE 3: This self-invocation calls a @Transactional method inside the same class.
        // Spring AOP proxy is bypassed here, so transaction behavior may not apply as expected.
        // Refactor this to go through a proxy-enabled boundary.
        return touchTaskWithinTransaction(taskId);
    }

    @Transactional
    public TaskDTO touchTaskWithinTransaction(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + taskId));
        return toDTO(task);
    }

    private TaskDTO toDTO(Task task) {
        return new TaskDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.isCompleted()
        );
    }

    private Task toEntity(TaskDTO taskDTO) {
        Task task = new Task();
        task.setId(taskDTO.getId());
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setCompleted(taskDTO.isCompleted());
        return task;
    }
}
