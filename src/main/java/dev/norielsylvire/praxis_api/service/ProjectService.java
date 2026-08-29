package dev.norielsylvire.praxis_api.service;

import dev.norielsylvire.praxis_api.repository.ProjectRepository;
import dev.norielsylvire.praxis_api.dto.ProjectDTO;
import dev.norielsylvire.praxis_api.model.Project;
import dev.norielsylvire.praxis_api.converter.ProjectConverter;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ProjectService {

	private final ProjectRepository projectRepository;

	public ProjectService(ProjectRepository projectRepository) {
		this.projectRepository = projectRepository;
	}

	public List<ProjectDTO> getAllProjects() {
		List<Project> projects = projectRepository.findAll();
		return new ProjectConverter().convertToDTOList(projects);
	}
}
