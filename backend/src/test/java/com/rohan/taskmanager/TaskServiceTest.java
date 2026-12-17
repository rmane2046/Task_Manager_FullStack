package com.rohan.taskmanager;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.rohan.taskmanager.exception.ResourceNotFoundException;
import com.rohan.taskmanager.model.Task;
import com.rohan.taskmanager.repository.TaskRepository;
import com.rohan.taskmanager.service.TaskService;

@SpringBootTest
class TaskServiceTest {

	
	@MockBean
    private TaskRepository taskRepository;

    @Autowired
    private TaskService taskService;

    @Test
    void createTask_setsDefaultValues() {
        Task task = new Task();
        task.setTitle("Learn Spring Boot");
        when(taskRepository.save(any(Task.class))).thenAnswer(inv -> inv.getArgument(0));

        Task saved = taskService.createTask(task);

        assertFalse(saved.isCompleted());
        assertNotNull(saved.getCreatedAt());
    }

    @Test
    void getTaskById_throwsWhenNotFound() {
        when(taskRepository.findById(123)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> taskService.getTaskById(123));
    }

    @Test
    void toggleTask_flipsCompletedStatus() {
        Task task = new Task();
        task.setCompleted(false);
        when(taskRepository.findById(1)).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenAnswer(inv -> inv.getArgument(0));

        Task result = taskService.toggleTask(1);

        assertTrue(result.isCompleted());
    }
}
