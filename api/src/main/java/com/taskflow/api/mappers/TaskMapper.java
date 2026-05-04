package com.taskflow.api.mappers;

import com.taskflow.api.dtos.task.TaskRequest;
import com.taskflow.api.dtos.task.TaskResponse;
import com.taskflow.api.entities.Task;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    Task mapDtoToTask(TaskRequest taskRequest);
    TaskResponse mapTaskToDto(Task task);
}
