package com.taskflow.api.exceptions;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceNotFoundException extends RuntimeException {
    private String title;

    public ResourceNotFoundException(String message, String title) {
        super(message);
        this.title = title;
    }
}
