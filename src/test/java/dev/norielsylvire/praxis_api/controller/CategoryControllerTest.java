package dev.norielsylvire.praxis_api.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import dev.norielsylvire.praxis_api.dto.CategoryDTO;
import dev.norielsylvire.praxis_api.dto.ProjectDTO;
import dev.norielsylvire.praxis_api.service.CategoryService;

@WebMvcTest(CategoryController.class)
class CategoryControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private CategoryService categoryService;

	@Test
	void testGetAllCategories() throws Exception {
		// Arrange
		ProjectDTO project = new ProjectDTO(1, "Project 1", "Description 1");
		CategoryDTO category1 = new CategoryDTO(1, "Category 1", "Description 1", project, "#FF5733", 1);
		CategoryDTO category2 = new CategoryDTO(2, "Category 2", "Description 2", project, "#33FF57", 2);

		List<CategoryDTO> categories = Arrays.asList(category1, category2);

		when(categoryService.getAllCategories()).thenReturn(categories);

		// Act & Assert
		mockMvc.perform(get("/categories"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(categories.size()))
				.andExpect(jsonPath("$[0].id").value(category1.getId()))
				.andExpect(jsonPath("$[0].name").value(category1.getName()))
				.andExpect(jsonPath("$[0].description").value(category1.getDescription()))
				.andExpect(jsonPath("$[0].project.id").value(category1.getProject().getId()))
				.andExpect(jsonPath("$[0].color").value(category1.getColor()))
				.andExpect(jsonPath("$[0].order").value(category1.getOrder()))
				.andExpect(jsonPath("$[1].id").value(category2.getId()))
				.andExpect(jsonPath("$[1].name").value(category2.getName()))
				.andExpect(jsonPath("$[1].description").value(category2.getDescription()))
				.andExpect(jsonPath("$[1].project.id").value(category2.getProject().getId()))
				.andExpect(jsonPath("$[1].color").value(category2.getColor()))
				.andExpect(jsonPath("$[1].order").value(category2.getOrder()));
		
		verify(categoryService, times(1))
			.getAllCategories();
	}
}
