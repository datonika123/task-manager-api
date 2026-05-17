package com.example.taskmanager;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TaskServiceTest {

	@Autowired
	private TaskService taskService;

	@Test
	void shouldCreateTask() {
		Task task = new Task();
		task.setTitle("Test Task");
		task.setDescription("Test Description");
		task.setStatus("TODO");

		Task saved = taskService.createTask(task);

		assertNotNull(saved.getId());
		assertEquals("Test Task", saved.getTitle());
	}

	@Test
	void shouldThrowWhenTaskNotFound() {
		assertThrows(RuntimeException.class, () -> {
			taskService.getTaskById(999L);
		});
	}

	@Test
	void shouldUpdateTaskStatus() {
		Task task = new Task();
		task.setTitle("Original");
		task.setStatus("TODO");
		Task saved = taskService.createTask(task);

		Task updated = new Task();
		updated.setTitle("Original");
		updated.setStatus("DONE");
		Task result = taskService.updateTask(saved.getId(), updated);

		assertEquals("DONE", result.getStatus());
	}
}
