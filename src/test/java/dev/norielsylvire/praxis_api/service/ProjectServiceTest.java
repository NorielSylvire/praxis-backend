package dev.norielsylvire.praxis_api.service;

import dev.norielsylvire.praxis_api.converter.ProjectConverter;
import dev.norielsylvire.praxis_api.dto.ProjectDTO;
import dev.norielsylvire.praxis_api.entity.Project;
import dev.norielsylvire.praxis_api.repository.ProjectRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjectServiceTest {

	@Mock
	private ProjectRepository projectRepository;

	@Mock
	private ProjectConverter projectConverter;

	@InjectMocks
	private ProjectService projectService;

	@Test
	void testGetAllProjects() {
		// Arrange
		Project project1 = new Project(1, "Project 1", "Description 1");
		Project project2 = new Project(2, "Project 2", "Description 2");
		List<Project> projects = List.of(project1, project2);

		ProjectDTO projectDTO1 = new ProjectDTO(1, "Project 1", "Description 1");
		ProjectDTO projectDTO2 = new ProjectDTO(2, "Project 2", "Description 2");
		List<ProjectDTO> projectDTOs = List.of(projectDTO1, projectDTO2);

		when(projectRepository.findAll()).thenReturn(projects);
		when(projectConverter.convertToDTOList(projects)).thenReturn(projectDTOs);

		// Act
		List<ProjectDTO> result = projectService.getAllProjects();

		// Assert
		assertEquals(2, result.size());
		assertEquals(projectDTOs, result);
		verify(projectRepository, times(1)).findAll();
		verify(projectConverter, times(1)).convertToDTOList(projects);
	}
}
