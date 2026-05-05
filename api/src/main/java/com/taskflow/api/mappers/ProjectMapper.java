package com.taskflow.api.mappers;

import com.taskflow.api.dtos.project.ProjectRequest;
import com.taskflow.api.dtos.project.ProjectResponse;
import com.taskflow.api.dtos.project.ProjectSummaryResponse;
import com.taskflow.api.entities.Project;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    Project mapDtoToProject(ProjectRequest projectRequest);
    ProjectSummaryResponse mapProjectToSummaryDto(Project project);
    ProjectResponse mapProjectToDto(Project project);
}
