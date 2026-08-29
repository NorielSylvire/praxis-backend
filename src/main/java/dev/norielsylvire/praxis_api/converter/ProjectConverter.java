package dev.norielsylvire.praxis_api.converter;

import

@Component
public class ProjectConverter {

	public ProjectDTO convertToDTO(Project project) {
		ProjectDTO projectDTO = new ProjectDTO();

		projectDTO.setId(project.getId());
		projectDTO.setTitle(project.getTitle());
		projectDTO.setDescription(project.getDescription());
		
		return projectDTO;
	}

	public Project convertToEntity(ProjectDTO projectDTO) {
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
