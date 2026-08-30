package dev.norielsylvire.praxis_api.converter;

import dev.norielsylvire.praxis_api.dto.CategoryDTO;
import dev.norielsylvire.praxis_api.entity.Category;
import dev.norielsylvire.praxis_api.dto.ProjectDTO;
import dev.norielsylvire.praxis_api.entity.Project;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CategoryConverterTest {

	private final CategoryConverter categoryConverter = new CategoryConverter();

	@Test
	void testConvertToDTO() {
		Category category = new Category();
		category.setId(1);
		category.setName("Test Category");
		category.setDescription("This is a test category.");
		category.setProject(new Project(1, "Test Project", "This is a test project."));
		category.setColor("#FF5733");
		category.setOrder(1);

		CategoryDTO categoryDTO = categoryConverter.convertToDTO(category);

		assertEquals(category.getId(), categoryDTO.getId());
		assertEquals(category.getName(), categoryDTO.getName());
		assertEquals(category.getDescription(), categoryDTO.getDescription());
		assertEquals(category.getProject().getId(), categoryDTO.getProject().getId());
		assertEquals(category.getColor(), categoryDTO.getColor());
		assertEquals(category.getOrder(), categoryDTO.getOrder());
	}

	@Test
	void testConvertToEntity() {
		CategoryDTO categoryDTO = new CategoryDTO();
		categoryDTO.setId(1);
		categoryDTO.setName("Test Category");
		categoryDTO.setDescription("This is a test category.");
		categoryDTO.setProject(new ProjectDTO(1, "Test Project", "This is a test project."));
		categoryDTO.setColor("#FF5733");
		categoryDTO.setOrder(1);

		Category category = categoryConverter.convertToEntity(categoryDTO);

		assertEquals(categoryDTO.getId(), category.getId());
		assertEquals(categoryDTO.getName(), category.getName());
		assertEquals(categoryDTO.getDescription(), category.getDescription());
		assertEquals(categoryDTO.getProject().getId(), category.getProject().getId());
		assertEquals(categoryDTO.getColor(), category.getColor());
		assertEquals(categoryDTO.getOrder(), category.getOrder());
	}

	@Test
	void testConvertToDTO_NullInput() {
		CategoryDTO categoryDTO = categoryConverter.convertToDTO(null);
		assertEquals(null, categoryDTO);
	}

	@Test
	void testConvertToEntity_NullInput() {
		Category category = categoryConverter.convertToEntity(null);
		assertEquals(null, category);
	}

	@Test
	void testConvertToDTOList() {
		Category category1 = new Category();
		category1.setId(1);
		category1.setName("Test Category 1");
		category1.setDescription("This is a test category 1.");
		category1.setProject(new Project(1, "Test Project", "This is a test project."));
		category1.setColor("#FF5733");
		category1.setOrder(1);

		Category category2 = new Category();
		category2.setId(2);
		category2.setName("Test Category 2");
		category2.setDescription("This is a test category 2.");
		category2.setProject(new Project(1, "Test Project", "This is a test project."));
		category2.setColor("#33FF57");
		category2.setOrder(2);

		List<Category> categories = List.of(category1, category2);
		List<CategoryDTO> categoryDTOs = categoryConverter.convertToDTOList(categories);

		assertEquals(categories.size(), categoryDTOs.size());
		for (int i = 0; i < categories.size(); i++) {
			assertEquals(categories.get(i).getId(), categoryDTOs.get(i).getId());
			assertEquals(categories.get(i).getName(), categoryDTOs.get(i).getName());
			assertEquals(categories.get(i).getDescription(), categoryDTOs.get(i).getDescription());
			assertEquals(categories.get(i).getProject().getId(), categoryDTOs.get(i).getProject().getId());
			assertEquals(categories.get(i).getColor(), categoryDTOs.get(i).getColor());
			assertEquals(categories.get(i).getOrder(), categoryDTOs.get(i).getOrder());
		}
	}

	@Test
	void testConvertToEntityList() {
		CategoryDTO categoryDTO1 = new CategoryDTO();
		categoryDTO1.setId(1);
		categoryDTO1.setName("Test Category 1");
		categoryDTO1.setDescription("This is a test category 1.");
		categoryDTO1.setProject(new ProjectDTO(1, "Test Project", "This is a test project."));
		categoryDTO1.setColor("#FF5733");
		categoryDTO1.setOrder(1);

		CategoryDTO categoryDTO2 = new CategoryDTO();
		categoryDTO2.setId(2);
		categoryDTO2.setName("Test Category 2");
		categoryDTO2.setDescription("This is a test category 2.");
		categoryDTO2.setProject(new ProjectDTO(1, "Test Project", "This is a test project."));
		categoryDTO2.setColor("#33FF57");
		categoryDTO2.setOrder(2);

		List<CategoryDTO> categoryDTOs = List.of(categoryDTO1, categoryDTO2);
		List<Category> categories = categoryConverter.convertToEntityList(categoryDTOs);

		assertEquals(categoryDTOs.size(), categories.size());
		for (int i = 0; i < categoryDTOs.size(); i++) {
			assertEquals(categoryDTOs.get(i).getId(), categories.get(i).getId());
			assertEquals(categoryDTOs.get(i).getName(), categories.get(i).getName());
			assertEquals(categoryDTOs.get(i).getDescription(), categories.get(i).getDescription());
			assertEquals(categoryDTOs.get(i).getProject().getId(), categories.get(i).getProject().getId());
			assertEquals(categoryDTOs.get(i).getColor(), categories.get(i).getColor());
			assertEquals(categoryDTOs.get(i).getOrder(), categories.get(i).getOrder());
		}
	}
}
