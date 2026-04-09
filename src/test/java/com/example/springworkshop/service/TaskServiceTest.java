package com.example.springworkshop.service;

import com.example.springworkshop.dto.TaskDTO;
import com.example.springworkshop.entity.Task;
import com.example.springworkshop.repository.TaskRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class TaskServiceTest {

    @Test
    void createTask_shouldSaveAndReturnMappedDto() {
        TaskRepository taskRepository = mock(TaskRepository.class);
        TaskTransactionalService taskTransactionalService = mock(TaskTransactionalService.class);
        TaskServiceImpl taskService = new TaskServiceImpl(taskRepository, taskTransactionalService);

        TaskDTO request = new TaskDTO("Demo", "Learn Spring", false);
        Task savedEntity = new Task(1L, "Demo", "Learn Spring", false);

        when(taskRepository.save(any(Task.class))).thenReturn(savedEntity);

        TaskDTO result = taskService.createTask(request);

        assertEquals("Demo", result.getTitle());
        assertEquals("Learn Spring", result.getDescription());
        assertFalse(result.isCompleted());
        verify(taskRepository, times(1)).save(any(Task.class));
    }
}
