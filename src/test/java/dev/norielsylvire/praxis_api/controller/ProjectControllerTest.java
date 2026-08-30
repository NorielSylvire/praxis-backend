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

import dev.norielsylvire.praxis_api.dto.ProjectDTO;
import dev.norielsylvire.praxis_api.service.ProjectService;

@WebMvcTest(ProjectController.class)
class ProjectControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProjectService projectService;

    @Test
    void testGetAllProjects() throws Exception {

        // Arrange
        ProjectDTO project1 =
            new ProjectDTO(1, "Project 1", "Description 1");

        ProjectDTO project2 =
            new ProjectDTO(2, "Project 2", "Description 2");

        List<ProjectDTO> projects = Arrays.asList(project1, project2);

        when(projectService.getAllProjects())
            .thenReturn(projects);

        // Act & Assert
        mockMvc.perform(get("/projects"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(projects.size()))

            .andExpect(jsonPath("$[0].id").value(project1.getId()))
            .andExpect(jsonPath("$[0].title").value(project1.getTitle()))
            .andExpect(jsonPath("$[0].description").value(project1.getDescription()))

            .andExpect(jsonPath("$[1].id").value(project2.getId()))
            .andExpect(jsonPath("$[1].title").value(project2.getTitle()))
            .andExpect(jsonPath("$[1].description").value(project2.getDescription()));

        verify(projectService, times(1))
            .getAllProjects();
    }
}
