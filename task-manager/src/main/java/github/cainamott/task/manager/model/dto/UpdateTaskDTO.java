package github.cainamott.task.manager.model.dto;

import github.cainamott.task.manager.model.enums.PriorityEnum;

public record UpdateTaskDTO(String title, PriorityEnum priority, Boolean done) {
}
