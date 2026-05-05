package com.taskflow.api.services.project;

import com.taskflow.api.dtos.project.ProjectRequest;
import com.taskflow.api.dtos.project.ProjectResponse;
import com.taskflow.api.dtos.project.ProjectSummaryResponse;
import com.taskflow.api.dtos.project.UpdateProjectDetailsRequest;
import com.taskflow.api.entities.Project;
import com.taskflow.api.exceptions.ResourceNotFoundException;
import com.taskflow.api.mappers.ProjectMapper;
import com.taskflow.api.repos.ProjectRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepo projectRepo;
    private final ProjectMapper projectMapper;

    public ProjectServiceImpl(ProjectRepo projectRepo, ProjectMapper projectMapper) {
        this.projectRepo = projectRepo;
        this.projectMapper = projectMapper;
    }

    public Project findProjectById(UUID projectId){
        return projectRepo.findById(projectId).orElseThrow(()->new ResourceNotFoundException("Project not found with Id: "+projectId,"PROJECT_NOT_FOUND"));
    }

    @Override
    public List<ProjectSummaryResponse> getAllProjects() {
        return projectRepo.findAll().stream().map(projectMapper::mapProjectToSummaryDto).toList();
    }

    @Override
    public ProjectSummaryResponse createProject(ProjectRequest projectRequest) {
        Project project= projectRepo.save(projectMapper.mapDtoToProject(projectRequest));
        return  projectMapper.mapProjectToSummaryDto(project);
    }

    @Override
    public ProjectResponse getProjectById(UUID projectId) {
        return projectMapper.mapProjectToDto(findProjectById(projectId));
    }

    @Override
    public ProjectSummaryResponse updateProject(UUID projectId, UpdateProjectDetailsRequest projectDetailsRequest) {
        Project project = findProjectById(projectId);
        project.setProjectName(Objects.requireNonNullElse(projectDetailsRequest.projectName(),project.getProjectName()));
        project.setProjectDescription(Objects.requireNonNullElse(projectDetailsRequest.projectDescription(),project.getProjectDescription()));
        return projectMapper.mapProjectToSummaryDto(projectRepo.save(project));
    }

    @Override
    public void deleteProject(UUID projectId) {
        Project project = findProjectById(projectId);
        projectRepo.delete(project);
    }
}
