package github.cainamott.task.manager.model;

import github.cainamott.task.manager.model.enums.PriorityEnum;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskModel {
    @Id
    public UUID id;

    public String title;
    public PriorityEnum priority;
    public Boolean done;
}
