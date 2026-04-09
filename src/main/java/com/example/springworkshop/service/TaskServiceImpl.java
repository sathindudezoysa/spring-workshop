package com.example.springworkshop.service;

import com.example.springworkshop.dto.TaskDTO;
import com.example.springworkshop.entity.Task;
import com.example.springworkshop.exception.TaskNotFoundException;
import com.example.springworkshop.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskTransactionalService taskTransactionalService;

    public TaskServiceImpl(TaskRepository taskRepository, TaskTransactionalService taskTransactionalService) {
        this.taskRepository = taskRepository;
        this.taskTransactionalService = taskTransactionalService;
    }

    @Override
    public TaskDTO createTask(TaskDTO taskDTO) {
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
        return taskTransactionalService.touchTaskWithinTransaction(taskId);
    }

    private TaskDTO toDTO(Task task) {
        return new TaskDTO(
                task.getTitle(),
                task.getDescription(),
                task.isCompleted()
        );
    }

    private Task toEntity(TaskDTO taskDTO) {
        Task task = new Task();
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setCompleted(taskDTO.isCompleted());
        return task;
    }
}
