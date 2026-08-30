package dev.norielsylvire.praxis_api.service;

import dev.norielsylvire.praxis_api.repository.TaskRepository;
import dev.norielsylvire.praxis_api.dto.TaskDTO;
import dev.norielsylvire.praxis_api.entity.Task;
import dev.norielsylvire.praxis_api.converter.TaskConverter;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TaskService {

	private final TaskRepository taskRepository;
	private final TaskConverter taskConverter;

	public TaskService(TaskRepository taskRepository, TaskConverter taskConverter) {
		this.taskRepository = taskRepository;
		this.taskConverter = taskConverter;
	}

	public List<TaskDTO> getAllTasks() {
		List<Task> tasks = taskRepository.findAll();
		return taskConverter.convertToDTOList(tasks);
	}
}
