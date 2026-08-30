package dev.norielsylvire.praxis_api.converter;

import dev.norielsylvire.praxis_api.dto.TaskDTO;
import dev.norielsylvire.praxis_api.entity.Task;
import dev.norielsylvire.praxis_api.dto.CategoryDTO;
import dev.norielsylvire.praxis_api.entity.Category;
import dev.norielsylvire.praxis_api.dto.ProjectDTO;
import dev.norielsylvire.praxis_api.entity.Project;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TaskConverterTest {

	private final TaskConverter taskConverter = new TaskConverter();

	@Test
	void testConvertToDTO() {
		Project project = new Project();
		project.setId(1);
		project.setTitle("Test Project");
		project.setDescription("This is a test project.");

		Task task = new Task();
		task.setId(1);
		task.setTitle("Test Task");
		task.setDescription("This is a test task.");
		task.setProject(project);
		task.setCategory(new Category(1, "Test Category", "This is a test category.", project, "#FF5733", 1));

		TaskDTO taskDTO = taskConverter.convertToDTO(task);

		assertEquals(task.getId(), taskDTO.getId());
		assertEquals(task.getTitle(), taskDTO.getTitle());
		assertEquals(task.getDescription(), taskDTO.getDescription());
		assertEquals(task.getProject().getId(), taskDTO.getProject().getId());
		assertEquals(task.getCategory().getId(), taskDTO.getCategory().getId());
	}

	@Test
	void testConvertToEntity() {
		ProjectDTO projectDTO = new ProjectDTO();
		projectDTO.setId(1);
		projectDTO.setTitle("Test Project");
		projectDTO.setDescription("This is a test project.");

		TaskDTO taskDTO = new TaskDTO();
		taskDTO.setId(1);
		taskDTO.setTitle("Test Task");
		taskDTO.setDescription("This is a test task.");
		taskDTO.setProject(projectDTO);
		taskDTO.setCategory(new CategoryDTO(1, "Test Category", "This is a test category.", projectDTO, "#FF5733", 1));

		Task task = taskConverter.convertToEntity(taskDTO);

		assertEquals(taskDTO.getId(), task.getId());
		assertEquals(taskDTO.getTitle(), task.getTitle());
		assertEquals(taskDTO.getDescription(), task.getDescription());
		assertEquals(taskDTO.getProject().getId(), task.getProject().getId());
		assertEquals(taskDTO.getCategory().getId(), task.getCategory().getId());
	}

	@Test
	void testConvertToDTO_NullInput() {
		TaskDTO taskDTO = taskConverter.convertToDTO(null);
		assertEquals(null, taskDTO);
	}

	@Test
	void testConvertToEntity_NullInput() {
		Task task = taskConverter.convertToEntity(null);
		assertEquals(null, task);
	}

	@Test
	void testConvertToDTOList() {
		Project project = new Project();
		project.setId(1);
		project.setTitle("Test Project");
		project.setDescription("This is a test project.");

		Category category = new Category();
		category.setId(1);
		category.setName("Test Category");
		category.setDescription("This is a test category.");
		category.setProject(project);
		category.setColor("#FF5733");
		category.setOrder(1);

		Task task1 = new Task();
		task1.setId(1);
		task1.setTitle("Test Task 1");
		task1.setDescription("This is a test task 1.");
		task1.setProject(project);
		task1.setCategory(category);

		Task task2 = new Task();
		task2.setId(2);
		task2.setTitle("Test Task 2");
		task2.setDescription("This is a test task 2.");
		task2.setProject(project);
		task2.setCategory(category);

		List<Task> tasks = List.of(task1, task2);
		List<TaskDTO> taskDTOs = taskConverter.convertToDTOList(tasks);

		assertEquals(tasks.size(), taskDTOs.size());
		for (int i = 0; i < tasks.size(); i++) {
			assertEquals(tasks.get(i).getId(), taskDTOs.get(i).getId());
			assertEquals(tasks.get(i).getTitle(), taskDTOs.get(i).getTitle());
			assertEquals(tasks.get(i).getDescription(), taskDTOs.get(i).getDescription());
			assertEquals(tasks.get(i).getProject().getId(), taskDTOs.get(i).getProject().getId());
			assertEquals(tasks.get(i).getCategory().getId(), taskDTOs.get(i).getCategory().getId());
		}
	}

	@Test
	void testConvertToEntityList() {
		ProjectDTO projectDTO = new ProjectDTO();
		projectDTO.setId(1);
		projectDTO.setTitle("Test Project");
		projectDTO.setDescription("This is a test project.");
		
		CategoryDTO categoryDTO = new CategoryDTO();
		categoryDTO.setId(1);
		categoryDTO.setName("Test Category");
		categoryDTO.setDescription("This is a test category.");
		categoryDTO.setProject(projectDTO);
		categoryDTO.setColor("#FF5733");
		categoryDTO.setOrder(1);

		TaskDTO taskDTO1 = new TaskDTO();
		taskDTO1.setId(1);
		taskDTO1.setTitle("Test Task 1");
		taskDTO1.setDescription("This is a test task 1.");
		taskDTO1.setProject(projectDTO);
		taskDTO1.setCategory(categoryDTO);
		
		TaskDTO taskDTO2 = new TaskDTO();
		taskDTO2.setId(2);
		taskDTO2.setTitle("Test Task 2");
		taskDTO2.setDescription("This is a test task 2.");
		taskDTO2.setProject(projectDTO);
		taskDTO2.setCategory(categoryDTO);

		List<TaskDTO> taskDTOs = List.of(taskDTO1, taskDTO2);
		List<Task> tasks = taskConverter.convertToEntityList(taskDTOs);

		assertEquals(taskDTOs.size(), tasks.size());
		for (int i = 0; i < taskDTOs.size(); i++) {
			assertEquals(taskDTOs.get(i).getId(), tasks.get(i).getId());
			assertEquals(taskDTOs.get(i).getTitle(), tasks.get(i).getTitle());
			assertEquals(taskDTOs.get(i).getDescription(), tasks.get(i).getDescription());
			assertEquals(taskDTOs.get(i).getProject().getId(), tasks.get(i).getProject().getId());
			assertEquals(taskDTOs.get(i).getCategory().getId(), tasks.get(i).getCategory().getId());
		}
	}
}
