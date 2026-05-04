package com.taskflow.api.services.project;

import com.taskflow.api.dtos.project.ProjectRequest;
import com.taskflow.api.dtos.project.ProjectResponse;
import com.taskflow.api.dtos.project.UpdateProjectDetailsRequest;

import java.util.List;
import java.util.UUID;

public interface ProjectService {
    List<ProjectResponse> getAllProjects();

    ProjectResponse createProject(ProjectRequest projectRequest);

    ProjectResponse getProjectById(UUID projectId);

    ProjectResponse updateProject(UUID projectId, UpdateProjectDetailsRequest projectDetailsRequest);

    void deleteProject(UUID projectId);
}
