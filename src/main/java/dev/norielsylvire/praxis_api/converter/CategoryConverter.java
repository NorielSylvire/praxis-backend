package dev.norielsylvire.praxis_api.converter;

import dev.norielsylvire.praxis_api.dto.CategoryDTO;
import dev.norielsylvire.praxis_api.entity.Category;
import dev.norielsylvire.praxis_api.converter.ProjectConverter;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
public class CategoryConverter {

	public CategoryDTO convertToDTO(Category category) {
		if (category == null) {
			return null;
		}

		CategoryDTO categoryDTO = new CategoryDTO();

		categoryDTO.setId(category.getId());
		categoryDTO.setName(category.getName());
		categoryDTO.setDescription(category.getDescription());
		categoryDTO.setProject(new ProjectConverter().convertToDTO(category.getProject()));
		categoryDTO.setColor(category.getColor());
		categoryDTO.setOrder(category.getOrder());
		
		return categoryDTO;
	}

	public Category convertToEntity(CategoryDTO categoryDTO) {
		if (categoryDTO == null) {
			return null;
		}

		Category category = new Category();

		category.setId(categoryDTO.getId());
		category.setName(categoryDTO.getName());
		category.setDescription(categoryDTO.getDescription());
		category.setProject(new ProjectConverter().convertToEntity(categoryDTO.getProject()));
		category.setColor(categoryDTO.getColor());
		category.setOrder(categoryDTO.getOrder());
		
		return category;
	}

	public List<CategoryDTO> convertToDTOList(List<Category> categories) {
		return categories.stream()
				.map(this::convertToDTO)
				.collect(Collectors.toList());
	}

	public List<Category> convertToEntityList(List<CategoryDTO> categoryDTOs) {
		return categoryDTOs.stream()
				.map(this::convertToEntity)
				.collect(Collectors.toList());
	}
}
