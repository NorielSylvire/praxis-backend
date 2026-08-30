package dev.norielsylvire.praxis_api.service;

import dev.norielsylvire.praxis_api.converter.TaskConverter;
import dev.norielsylvire.praxis_api.dto.TaskDTO;
import dev.norielsylvire.praxis_api.entity.Task;
import dev.norielsylvire.praxis_api.dto.ProjectDTO;
import dev.norielsylvire.praxis_api.entity.Project;
import dev.norielsylvire.praxis_api.dto.CategoryDTO;
import dev.norielsylvire.praxis_api.entity.Category;
import dev.norielsylvire.praxis_api.repository.TaskRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {
	
	@Mock
	private TaskRepository taskRepository;

	@Mock
	private TaskConverter taskConverter;

	@InjectMocks
	private TaskService taskService;

	@Test
	void testGetAllTasks() {
		// Arrange
		Project project = new Project(1, "Project 1", "Description 1");
		ProjectDTO projectDTO = new ProjectDTO(1, "Project 1", "Description 1");

		Category category = new Category(1, "Category 1", "Description 1", project, "#FF5733", 1);
		CategoryDTO categoryDTO = new CategoryDTO(1, "Category 1", "Description 1", projectDTO, "#FF5733", 1);

		Task task1 = new Task(1, "Task 1", "Description 1", project, category);
		Task task2 = new Task(2, "Task 2", "Description 2", project, category);
		List<Task> tasks = List.of(task1, task2);

		TaskDTO taskDTO1 = new TaskDTO(1, "Task 1", "Description 1", projectDTO, categoryDTO);
		TaskDTO taskDTO2 = new TaskDTO(2, "Task 2", "Description 2", projectDTO, categoryDTO);
		List<TaskDTO> taskDTOs = List.of(taskDTO1, taskDTO2);

		when(taskRepository.findAll()).thenReturn(tasks);
		when(taskConverter.convertToDTOList(tasks)).thenReturn(taskDTOs);

		// Act
		List<TaskDTO> result = taskService.getAllTasks();

		// Assert
		assertEquals(2, result.size());
		assertEquals(taskDTOs, result);
		verify(taskRepository, times(1)).findAll();
		verify(taskConverter, times(1)).convertToDTOList(tasks);
	}
}
