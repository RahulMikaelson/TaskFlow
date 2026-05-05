package com.taskflow.api.services.project;

import com.taskflow.api.dtos.project.ProjectRequest;
import com.taskflow.api.dtos.project.ProjectResponse;
import com.taskflow.api.dtos.project.ProjectSummaryResponse;
import com.taskflow.api.dtos.project.UpdateProjectDetailsRequest;
import com.taskflow.api.entities.Project;

import java.util.List;
import java.util.UUID;

public interface ProjectService {
    Project findProjectById(UUID projectId);

    List<ProjectSummaryResponse> getAllProjects();

    ProjectSummaryResponse createProject(ProjectRequest projectRequest);

    ProjectResponse getProjectById(UUID projectId);

    ProjectSummaryResponse updateProject(UUID projectId, UpdateProjectDetailsRequest projectDetailsRequest);

    void deleteProject(UUID projectId);
}
