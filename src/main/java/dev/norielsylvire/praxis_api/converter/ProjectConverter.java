package dev.norielsylvire.praxis_api.converter;

import dev.norielsylvire.praxis_api.dto.ProjectDTO;
import dev.norielsylvire.praxis_api.entity.Project;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
public class ProjectConverter {

	public ProjectDTO convertToDTO(Project project) {
		if (project == null) {
			return null;
		}

		ProjectDTO projectDTO = new ProjectDTO();

		projectDTO.setId(project.getId());
		projectDTO.setTitle(project.getTitle());
		projectDTO.setDescription(project.getDescription());
		
		return projectDTO;
	}

	public Project convertToEntity(ProjectDTO projectDTO) {
		if (projectDTO == null) {
			return null;
		}

		Project project = new Project();

		project.setId(projectDTO.getId());
		project.setTitle(projectDTO.getTitle());
		project.setDescription(projectDTO.getDescription());
		
		return project;
	}

	public List<ProjectDTO> convertToDTOList(List<Project> projects) {
		return projects.stream()
				.map(this::convertToDTO)
				.collect(Collectors.toList());
	}

	public List<Project> convertToEntityList(List<ProjectDTO> projectDTOs) {
		return projectDTOs.stream()
				.map(this::convertToEntity)
				.collect(Collectors.toList());
	}
}
