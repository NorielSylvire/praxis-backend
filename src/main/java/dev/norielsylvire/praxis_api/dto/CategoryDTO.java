package dev.norielsylvire.praxis_api.dto;

public class CategoryDTO {
	private Integer id;
	private String name;
	private String description;
	private ProjectDTO project;
	private String color;
	private Integer order;

	public CategoryDTO() {
	}

	public CategoryDTO(Integer id, String name, String description, ProjectDTO project, String color, Integer order) {
		this.id = id;
		this.name = name;
		this.description = description;
		this.project = project;
		this.color = color;
		this.order = order;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public ProjectDTO getProject() {
		return project;
	}

	public void setProject(ProjectDTO project) {
		this.project = project;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public Integer getOrder() {
		return order;
	}

	public void setOrder(Integer order) {
		this.order = order;
	}
}
