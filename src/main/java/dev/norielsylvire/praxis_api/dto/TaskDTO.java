public class TaskDTO {
	private Long id;
	private String title;
	private String description;
	private ProjectDTO project;
	private CategoryDTO category;

	public TaskDTO() {
	}

	public TaskDTO(Long id, String title, String description, ProjectDTO project, CategoryDTO category) {
		this.id = id;
		this.title = title;
		this.description = description;
		this.project = project;
		this.category = category;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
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

	public CategoryDTO getCategory() {
		return category;
	}

	public void setCategory(CategoryDTO category) {
		this.category = category;
	}
}
