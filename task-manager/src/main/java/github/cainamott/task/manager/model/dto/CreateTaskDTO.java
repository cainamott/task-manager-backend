package github.cainamott.task.manager.model.dto;

import github.cainamott.task.manager.model.enums.PriorityEnum;

public record CreateTaskDTO(
        String title,
        PriorityEnum priority
) {
}
