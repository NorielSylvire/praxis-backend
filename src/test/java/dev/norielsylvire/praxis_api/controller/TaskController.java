package dev.norielsylvire.praxis_api.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import dev.norielsylvire.praxis_api.dto.TaskDTO;
import dev.norielsylvire.praxis_api.dto.CategoryDTO;
import dev.norielsylvire.praxis_api.dto.ProjectDTO;
import dev.norielsylvire.praxis_api.service.TaskService;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private TaskService taskService;

	@Test
	void testGetAllTasks() throws Exception {

		// Arrange
		ProjectDTO project = new ProjectDTO(1, "Project 1", "Description 1");
		CategoryDTO category = new CategoryDTO(1, "Category 1", "Description 1", project, "#FF5733", 1);

		TaskDTO task1 = new TaskDTO(1, "Task 1", "Description 1", project, category);
		TaskDTO task2 = new TaskDTO(2, "Task 2", "Description 2", project, category);

		List<TaskDTO> tasks = Arrays.asList(task1, task2);

		when(taskService.getAllTasks())
			.thenReturn(tasks);

		// Act & Assert
		mockMvc.perform(get("/tasks"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.length()").value(tasks.size()))

			.andExpect(jsonPath("$[0].id").value(task1.getId()))
			.andExpect(jsonPath("$[0].title").value(task1.getTitle()))
			.andExpect(jsonPath("$[0].description").value(task1.getDescription()))
			.andExpect(jsonPath("$[0].project.id").value(task1.getProject().getId()))
			.andExpect(jsonPath("$[0].category.id").value(task1.getCategory().getId()))

			.andExpect(jsonPath("$[1].id").value(task2.getId()))
			.andExpect(jsonPath("$[1].title").value(task2.getTitle()))
			.andExpect(jsonPath("$[1].description").value(task2.getDescription()))
			.andExpect(jsonPath("$[1].project.id").value(task2.getProject().getId()))
			.andExpect(jsonPath("$[1].category.id").value(task2.getCategory().getId()));

		verify(taskService, times(1))
			.getAllTasks();
	}
}
