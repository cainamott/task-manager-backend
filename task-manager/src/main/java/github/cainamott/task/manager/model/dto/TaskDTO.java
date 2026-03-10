package github.cainamott.task.manager.model.dto;

import github.cainamott.task.manager.model.enums.PriorityEnum;
import lombok.Builder;

import java.util.UUID;

@Builder
public record TaskDTO(UUID id, String title, PriorityEnum priority, Boolean done) {
}
