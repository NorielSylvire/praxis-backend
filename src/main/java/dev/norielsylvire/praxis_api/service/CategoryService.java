package dev.norielsylvire.praxis_api.service;

import dev.norielsylvire.praxis_api.entity.Category;
import dev.norielsylvire.praxis_api.repository.CategoryRepository;
import dev.norielsylvire.praxis_api.dto.CategoryDTO;
import dev.norielsylvire.praxis_api.converter.CategoryConverter;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class CategoryService {
	
	private final CategoryRepository categoryRepository;
	private final CategoryConverter categoryConverter;

	public CategoryService(CategoryRepository categoryRepository, CategoryConverter categoryConverter) {
		this.categoryRepository = categoryRepository;
		this.categoryConverter = categoryConverter;
	}

	public List<CategoryDTO> getAllCategories() {
		List<Category> categories = categoryRepository.findAll();
		return categoryConverter.convertToDTOList(categories);
	}
}
