package dev.norielsylvire.praxis_api.service;

import dev.norielsylvire.praxis_api.converter.CategoryConverter;
import dev.norielsylvire.praxis_api.dto.CategoryDTO;
import dev.norielsylvire.praxis_api.entity.Category;
import dev.norielsylvire.praxis_api.dto.ProjectDTO;
import dev.norielsylvire.praxis_api.entity.Project;
import dev.norielsylvire.praxis_api.repository.CategoryRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {
	
	@Mock
	private CategoryRepository categoryRepository;

	@Mock
	private CategoryConverter categoryConverter;

	@InjectMocks
	private CategoryService categoryService;

	@Test
	void testGetAllCategories() {
		// Arrange
		Project project = new Project(1, "Project 1", "Description 1");
		ProjectDTO projectDTO = new ProjectDTO(1, "Project 1", "Description 1");

		Category category1 = new Category(1, "Category 1", "Description 1", project, "#FF5733", 1);
		Category category2 = new Category(2, "Category 2", "Description 2", project, "#33FF57", 2);
		List<Category> categories = List.of(category1, category2);

		CategoryDTO categoryDTO1 = new CategoryDTO(1, "Category 1", "Description 1", projectDTO, "#FF5733", 1);
		CategoryDTO categoryDTO2 = new CategoryDTO(2, "Category 2", "Description 2", projectDTO, "#33FF57", 2);
		List<CategoryDTO> categoryDTOs = List.of(categoryDTO1, categoryDTO2);

		when(categoryRepository.findAll()).thenReturn(categories);
		when(categoryConverter.convertToDTOList(categories)).thenReturn(categoryDTOs);

		// Act
		List<CategoryDTO> result = categoryService.getAllCategories();

		// Assert
		assertEquals(2, result.size());
		assertEquals(categoryDTOs, result);
		verify(categoryRepository, times(1)).findAll();
		verify(categoryConverter, times(1)).convertToDTOList(categories);
	}
}
