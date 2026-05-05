package com.taskflow.api.services.task;

import com.taskflow.api.dtos.task.TaskRequest;
import com.taskflow.api.dtos.task.TaskResponse;
import com.taskflow.api.dtos.task.UpdateTaskRequest;
import com.taskflow.api.dtos.task.UpdateTaskStatusRequest;
import com.taskflow.api.entities.Project;
import com.taskflow.api.entities.Task;
import com.taskflow.api.entities.User;
import com.taskflow.api.exceptions.ResourceNotFoundException;
import com.taskflow.api.mappers.TaskMapper;
import com.taskflow.api.repos.TaskRepo;
import com.taskflow.api.services.project.ProjectService;
import com.taskflow.api.services.user.UserService;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepo taskRepo;
    private final ProjectService projectService;
    private final UserService userService;
    private final TaskMapper taskMapper;

    public TaskServiceImpl(TaskRepo taskRepo, ProjectService projectService, UserService userService, TaskMapper taskMapper) {
        this.taskRepo = taskRepo;
        this.projectService = projectService;
        this.userService = userService;
        this.taskMapper = taskMapper;
    }

    public Task findTaskById(UUID taskId){
        return taskRepo.findById(taskId).orElseThrow(()->new ResourceNotFoundException("Task not found with id: "+taskId,"TASK_NOT_FOUND"));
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
    public TaskResponse updateTask(UUID taskId, UpdateTaskRequest updateTaskRequest) {
        User user = userService.findUserById(updateTaskRequest.userId());
        Task task= findTaskById(taskId);
        task.setTaskName(updateTaskRequest.taskName());
        task.setTaskDescription(updateTaskRequest.taskDescription());
        task.setTaskStatus(updateTaskRequest.taskStatus());
        task.setUser(user);
        return taskMapper.mapTaskToDto(taskRepo.save(task));
    }

    @Override
    public TaskResponse updateTaskStatus(UUID taskId, UpdateTaskStatusRequest taskStatusRequest) {
        Task task = findTaskById(taskId);
        task.setTaskStatus(Objects.requireNonNullElse(taskStatusRequest.taskStatus(),task.getTaskStatus()));
        return  taskMapper.mapTaskToDto(taskRepo.save(task));
    }

    @Override
    public TaskResponse assignUser(UUID taskId, UUID userId) {
        User user = userService.findUserById(userId);
        Task task = findTaskById(taskId);
        task.setUser(user);
        return taskMapper.mapTaskToDto(taskRepo.save(task));
    }
}
