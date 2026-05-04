package com.taskflow.api.controllers;

import com.taskflow.api.dtos.task.TaskRequest;
import com.taskflow.api.dtos.task.TaskResponse;
import com.taskflow.api.dtos.task.UpdateTaskDetailsRequest;
import com.taskflow.api.dtos.task.UpdateTaskStatusRequest;
import com.taskflow.api.services.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks(){
        List<TaskResponse> tasks = taskService.getAllTasks();
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@RequestBody TaskRequest taskRequest){
        TaskResponse task = taskService.createTask(taskRequest);
        return new ResponseEntity<>(task,HttpStatus.CREATED);
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable UUID taskId){
        TaskResponse task = taskService.getTaskById(taskId);
        return  new ResponseEntity<>(task, HttpStatus.OK);
    }

    @PatchMapping("/{taskId}/updateDetails")
    public ResponseEntity<TaskResponse> updateTaskDetails(@PathVariable UUID taskId, @RequestBody UpdateTaskDetailsRequest taskDetailsRequest){
        TaskResponse taskResponse = taskService.updateTaskDetails(taskId,taskDetailsRequest);
        return  new ResponseEntity<>(taskResponse, HttpStatus.OK);
    }

    @PatchMapping("/{taskId}/updateStatus")
    public ResponseEntity<TaskResponse> updateTaskStatus(@PathVariable UUID taskId, @RequestBody UpdateTaskStatusRequest taskStatusRequest){
        TaskResponse taskResponse = taskService.updateTaskStatus(taskId,taskStatusRequest);
        return  new ResponseEntity<>(taskResponse,HttpStatus.OK);
    }

    @DeleteMapping("/{taskId}")
    public  ResponseEntity<?> deleteTask(@PathVariable UUID taskId){
        taskService.deleteTask(taskId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
