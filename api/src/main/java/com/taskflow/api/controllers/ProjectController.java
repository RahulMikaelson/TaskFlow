package com.taskflow.api.controllers;

import com.taskflow.api.dtos.error.ErrorResponse;
import com.taskflow.api.dtos.project.ProjectRequest;
import com.taskflow.api.dtos.project.ProjectResponse;
import com.taskflow.api.dtos.project.ProjectSummaryResponse;
import com.taskflow.api.dtos.project.UpdateProjectDetailsRequest;
import com.taskflow.api.dtos.task.TaskRequest;
import com.taskflow.api.dtos.task.TaskResponse;
import com.taskflow.api.services.project.ProjectService;
import com.taskflow.api.services.task.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/projects")
@Tag(name = "Project APIs", description = "Operations related to projects")
public class ProjectController {

    private final ProjectService projectService;
    private final TaskService taskService;

    public ProjectController(ProjectService projectService, TaskService taskService) {
        this.projectService = projectService;
        this.taskService = taskService;
    }


    @GetMapping
    @Operation(summary = "Get all projects")
    @ApiResponse(
            responseCode = "200",
            content = @Content(
                    mediaType = "application/json",
                    array = @ArraySchema(
                            schema = @Schema(implementation = ProjectResponse.class)
                    )
            )
    )
    public ResponseEntity<List<ProjectSummaryResponse>> getAllProjects() {
        List<ProjectSummaryResponse> projectSummaryResponses = projectService.getAllProjects();
        return new ResponseEntity<>(projectSummaryResponses, HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Create new project")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ProjectResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            ),

    })
    public ResponseEntity<ProjectSummaryResponse> createProject(@RequestBody ProjectRequest projectRequest) {
        ProjectSummaryResponse projectSummaryResponse = projectService.createProject(projectRequest);
        return new ResponseEntity<>(projectSummaryResponse, HttpStatus.CREATED);
    }

    @PostMapping("/{projectId}/tasks")
    @Operation(summary = "Create new task")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    content = @Content(
                            schema = @Schema(implementation = TaskResponse.class),
                            mediaType = "application/json"
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class),
                            mediaType = "application/json"
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class),
                            mediaType = "application/json"
                    )
            ),
    })
    public ResponseEntity<TaskResponse> createTask(
            @Parameter(description = "Id of the project to which task to be added", required = true)
            @PathVariable UUID projectId,
            @RequestBody TaskRequest taskRequest
    ) {
        TaskResponse task = taskService.createTask(projectId,taskRequest);
        return new ResponseEntity<>(task, HttpStatus.CREATED);
    }

    @GetMapping("/{projectId}/tasks")
    @Operation(summary = "Get project tasks")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ProjectResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    public ResponseEntity<ProjectResponse> getProjectById(
            @Parameter(description = "Id of the project that need to be retrieved", required = true)
            @PathVariable UUID projectId
    ) {
        ProjectResponse projectResponse = projectService.getProjectById(projectId);
        return new ResponseEntity<>(projectResponse, HttpStatus.OK);
    }

    @PatchMapping("/{projectId}")
    @Operation(summary = "Update project's details")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ProjectResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    public ResponseEntity<ProjectSummaryResponse> updateProjectDetails(
            @Parameter(description = "id of the project that need to be retrieved", required = true)
            @PathVariable UUID projectId,
            @RequestBody UpdateProjectDetailsRequest projectDetailsRequest
    ) {
        ProjectSummaryResponse projectSummaryResponse = projectService.updateProject(projectId,projectDetailsRequest);
        return new ResponseEntity<>(projectSummaryResponse,HttpStatus.OK);
    }

    @DeleteMapping("/{projectId}")
    @Operation(summary = "Delete project")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    public ResponseEntity<Void> deleteProject(
            @Parameter(description = "Id of the project that needs to be deleted", required = true)
            @PathVariable UUID projectId
    ) {
        projectService.deleteProject(projectId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
