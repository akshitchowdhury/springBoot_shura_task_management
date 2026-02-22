package com.example.management.task.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class TaskDto {

private Long id;

private String title;
private String description;
private String status;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Integer priority;

private String priorityLabel;


}
