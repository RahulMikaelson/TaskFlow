package com.taskflow.api.controllers;

import com.taskflow.api.dtos.error.ErrorResponse;
import com.taskflow.api.dtos.task.TaskResponse;
import com.taskflow.api.dtos.task.UpdateTaskRequest;
import com.taskflow.api.dtos.task.UpdateTaskStatusRequest;
import com.taskflow.api.services.task.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tasks")
@Tag(name = "Task APIs", description = "Operations relates to tasks")
public class TaskController {

    private final TaskService taskService;

    private TaskController(TaskService taskService) {
        this.taskService = taskService;
    }


    @GetMapping("/{taskId}")
    @Operation(summary = "Get task")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    content = @Content(
                            schema = @Schema(implementation = TaskResponse.class),
                            mediaType = "application/json"
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class),
                            mediaType = "application/json"
                    )
            )
    })
    public ResponseEntity<TaskResponse> getTaskById(
            @Parameter(description = "Id of the task that need to be retrieved", required = true)
            @PathVariable UUID taskId
    ) {
        TaskResponse task = taskService.getTaskById(taskId);
        return new ResponseEntity<>(task, HttpStatus.OK);
    }

    @PutMapping("/{taskId}")
    @Operation(summary = "Update task's details")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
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
            )
    })
    public ResponseEntity<TaskResponse> updateTask(
            @Parameter(description = "Id of the task that need to be retrieved", required = true)
            @PathVariable UUID taskId,
            @RequestBody UpdateTaskRequest updateTaskRequest
    ) {
        TaskResponse taskResponse = taskService.updateTask(taskId, updateTaskRequest);
        return new ResponseEntity<>(taskResponse, HttpStatus.OK);
    }

    @PatchMapping("/{taskId}/updateStatus")
    @Operation(summary = "Update task's status")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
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
    public ResponseEntity<TaskResponse> updateTaskStatus(
            @Parameter(description = "Id of the task to be updated", required = true)
            @PathVariable UUID taskId,
            @RequestBody UpdateTaskStatusRequest taskStatusRequest
    ) {
        TaskResponse taskResponse = taskService.updateTaskStatus(taskId, taskStatusRequest);
        return new ResponseEntity<>(taskResponse, HttpStatus.OK);
    }

    @DeleteMapping("/{taskId}")
    @Operation(summary = "Delete task")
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
    public ResponseEntity<Void> deleteTask(
            @Parameter(description = "Id of the task that needs to be deleted", required = true)
            @PathVariable UUID taskId
    ) {
        taskService.deleteTask(taskId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PatchMapping("/{taskId}/user/{userId}")
    @Operation(summary = "Assign user")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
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
    public  ResponseEntity<TaskResponse> assignUser(
            @Parameter(description = "The ID of the task the user is being assigned to", required = true)
            @PathVariable UUID taskId,
            @Parameter(description = "The ID of the user being assigned to the task.", required = true)
            @PathVariable UUID userId
    ){
        TaskResponse taskResponse = taskService.assignUser(taskId,userId);
        return new ResponseEntity<>(taskResponse, HttpStatus.OK);
    }
}
