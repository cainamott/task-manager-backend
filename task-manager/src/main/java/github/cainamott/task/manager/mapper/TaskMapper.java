package github.cainamott.task.manager.mapper;

import github.cainamott.task.manager.model.TaskModel;
import github.cainamott.task.manager.model.dto.TaskDTO;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class TaskMapper {

    public TaskDTO toDto(TaskModel task){
        System.out.println("Chegu no mapper toDto");
        return TaskDTO
                .builder()
                .id(task.getId())
                .title(task.getTitle())
                .priority(task.getPriority())
                .done(task.getDone())
                .build();
    }
}
