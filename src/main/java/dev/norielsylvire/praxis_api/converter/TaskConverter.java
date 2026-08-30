package dev.norielsylvire.praxis_api.converter;

import dev.norielsylvire.praxis_api.dto.TaskDTO;
import dev.norielsylvire.praxis_api.entity.Task;
import dev.norielsylvire.praxis_api.converter.ProjectConverter;
import dev.norielsylvire.praxis_api.converter.CategoryConverter;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
public class TaskConverter {

	public TaskDTO convertToDTO(Task task) {
		if (task == null) {
			return null;
		}

		TaskDTO taskDTO = new TaskDTO();

		taskDTO.setId(task.getId());
		taskDTO.setTitle(task.getTitle());
		taskDTO.setDescription(task.getDescription());
		taskDTO.setProject(new ProjectConverter().convertToDTO(task.getProject()));
		taskDTO.setCategory(new CategoryConverter().convertToDTO(task.getCategory()));
		
		return taskDTO;
	}

	public Task convertToEntity(TaskDTO taskDTO) {
		if (taskDTO == null) {
			return null;
		}

		Task task = new Task();

		task.setId(taskDTO.getId());
		task.setTitle(taskDTO.getTitle());
		task.setDescription(taskDTO.getDescription());
		task.setProject(new ProjectConverter().convertToEntity(taskDTO.getProject()));
		task.setCategory(new CategoryConverter().convertToEntity(taskDTO.getCategory()));
		
		return task;
	}

	public List<TaskDTO> convertToDTOList(List<Task> tasks) {
		return tasks.stream()
				.map(this::convertToDTO)
				.collect(Collectors.toList());
	}

	public List<Task> convertToEntityList(List<TaskDTO> taskDTOs) {
		return taskDTOs.stream()
				.map(this::convertToEntity)
				.collect(Collectors.toList());
	}
}
