package dev.norielsylvire.praxis_api.converter;

import dev.norielsylvire.praxis_api.dto.ProjectDTO;
import dev.norielsylvire.praxis_api.entity.Project;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProjectConverterTest {

	private final ProjectConverter projectConverter = new ProjectConverter();

	@Test
	void testConvertToDTO() {
		Project project = new Project();
		project.setId(1);
		project.setTitle("Test Project");
		project.setDescription("This is a test project.");

		ProjectDTO projectDTO = projectConverter.convertToDTO(project);

		assertEquals(project.getId(), projectDTO.getId());
		assertEquals(project.getTitle(), projectDTO.getTitle());
		assertEquals(project.getDescription(), projectDTO.getDescription());
	}

	@Test
	void testConvertToEntity() {
		ProjectDTO projectDTO = new ProjectDTO();
		projectDTO.setId(1);
		projectDTO.setTitle("Test Project");
		projectDTO.setDescription("This is a test project.");

		Project project = projectConverter.convertToEntity(projectDTO);

		assertEquals(projectDTO.getId(), project.getId());
		assertEquals(projectDTO.getTitle(), project.getTitle());
		assertEquals(projectDTO.getDescription(), project.getDescription());
	}

	@Test
	void testConvertToDTO_NullInput() {
		ProjectDTO projectDTO = projectConverter.convertToDTO(null);
		assertEquals(null, projectDTO);
	}

	@Test
	void testConvertToEntity_NullInput() {
		Project project = projectConverter.convertToEntity(null);
		assertEquals(null, project);
	}

	@Test
	void testConvertToDTOList() {
		Project project1 = new Project();
		project1.setId(1);
		project1.setTitle("Test Project 1");
		project1.setDescription("This is a test project 1.");

		Project project2 = new Project();
		project2.setId(2);
		project2.setTitle("Test Project 2");
		project2.setDescription("This is a test project 2.");

		List<Project> projects = List.of(project1, project2);
		List<ProjectDTO> projectDTOs = projectConverter.convertToDTOList(projects);

		assertEquals(projects.size(), projectDTOs.size());
		for (int i = 0; i < projects.size(); i++) {
			assertEquals(projects.get(i).getId(), projectDTOs.get(i).getId());
			assertEquals(projects.get(i).getTitle(), projectDTOs.get(i).getTitle());
			assertEquals(projects.get(i).getDescription(), projectDTOs.get(i).getDescription());
		}
	}

	@Test
	void testConvertToEntityList() {
		ProjectDTO projectDTO1 = new ProjectDTO();
		projectDTO1.setId(1);
		projectDTO1.setTitle("Test Project 1");
		projectDTO1.setDescription("This is a test project 1.");

		ProjectDTO projectDTO2 = new ProjectDTO();
		projectDTO2.setId(2);
		projectDTO2.setTitle("Test Project 2");
		projectDTO2.setDescription("This is a test project 2.");

		List<ProjectDTO> projectDTOs = List.of(projectDTO1, projectDTO2);
		List<Project> projects = projectConverter.convertToEntityList(projectDTOs);

		assertEquals(projectDTOs.size(), projects.size());
		for (int i = 0; i < projectDTOs.size(); i++) {
			assertEquals(projectDTOs.get(i).getId(), projects.get(i).getId());
			assertEquals(projectDTOs.get(i).getTitle(), projects.get(i).getTitle());
			assertEquals(projectDTOs.get(i).getDescription(), projects.get(i).getDescription());
		}
	}
}
