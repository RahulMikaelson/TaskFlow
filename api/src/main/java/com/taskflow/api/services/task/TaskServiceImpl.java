package com.taskflow.api.services.task;

import com.taskflow.api.dtos.task.TaskRequest;
import com.taskflow.api.dtos.task.TaskResponse;
import com.taskflow.api.dtos.task.UpdateTaskDetailsRequest;
import com.taskflow.api.dtos.task.UpdateTaskStatusRequest;
import com.taskflow.api.entities.Project;
import com.taskflow.api.entities.Task;
import com.taskflow.api.exceptions.ResourceNotFoundException;
import com.taskflow.api.mappers.TaskMapper;
import com.taskflow.api.repos.TaskRepo;
import com.taskflow.api.services.project.ProjectService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepo taskRepo;
    private final ProjectService projectService;
    private final TaskMapper taskMapper;

    public TaskServiceImpl(TaskRepo taskRepo, ProjectService projectService, TaskMapper taskMapper) {
        this.taskRepo = taskRepo;
        this.projectService = projectService;
        this.taskMapper = taskMapper;
    }

    public Task findTaskById(UUID taskId){
        return taskRepo.findById(taskId).orElseThrow(()->new ResourceNotFoundException("Task not found with id: "+taskId,"TASK_NOT_FOUND"));
    }

    @Override
    public List<TaskResponse> getAllTasks() {
        return taskRepo.findAll().stream().map(taskMapper::mapTaskToDto).toList();
    }

    @Override
    public TaskResponse createTask(UUID projectId,TaskRequest taskRequest) {
        Project project = projectService.findProjectById(projectId);
        Task task = taskMapper.mapDtoToTask(taskRequest);
        task.setProject(project);
        return taskMapper.mapTaskToDto(taskRepo.save(task));
    }

    @Override
    public TaskResponse getTaskById(UUID taskId) {
        return taskMapper.mapTaskToDto(findTaskById(taskId));
    }

    @Override
    public void deleteTask(UUID taskId) {
        Task task = findTaskById(taskId);
        taskRepo.delete(task);
    }

    @Override
    public TaskResponse updateTaskDetails(UUID taskId, UpdateTaskDetailsRequest taskDetailsRequest) {
        Task task= findTaskById(taskId);
        task.setTaskName(Objects.requireNonNullElse(taskDetailsRequest.taskName(),task.getTaskName()));
        task.setTaskDescription(Objects.requireNonNullElse(taskDetailsRequest.taskDescription(),task.getTaskDescription()));
        return taskMapper.mapTaskToDto(taskRepo.save(task));
    }

    @Override
    public TaskResponse updateTaskStatus(UUID taskId, UpdateTaskStatusRequest taskStatusRequest) {
        Task task = findTaskById(taskId);
        task.setTaskStatus(Objects.requireNonNullElse(taskStatusRequest.taskStatus(),task.getTaskStatus()));
        return  taskMapper.mapTaskToDto(taskRepo.save(task));
    }
}
