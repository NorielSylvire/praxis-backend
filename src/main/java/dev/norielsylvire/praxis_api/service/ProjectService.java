package dev.norielsylvire.praxis_api.service;

import dev.norielsylvire.praxis_api.repository.ProjectRepository;
import dev.norielsylvire.praxis_api.dto.ProjectDTO;
import dev.norielsylvire.praxis_api.entity.Project;
import dev.norielsylvire.praxis_api.converter.ProjectConverter;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ProjectService {

	private final ProjectRepository projectRepository;
	private final ProjectConverter projectConverter;

	public ProjectService(ProjectRepository projectRepository, ProjectConverter projectConverter) {
		this.projectRepository = projectRepository;
		this.projectConverter = projectConverter;
	}

	public List<ProjectDTO> getAllProjects() {
		List<Project> projects = projectRepository.findAll();
		return projectConverter.convertToDTOList(projects);
	}
}
