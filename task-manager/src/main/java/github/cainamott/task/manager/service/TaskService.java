package github.cainamott.task.manager.service;

import github.cainamott.task.manager.mapper.TaskMapper;
import github.cainamott.task.manager.model.dto.CreateTaskDTO;
import github.cainamott.task.manager.model.dto.TaskDTO;
import github.cainamott.task.manager.model.TaskModel;
import github.cainamott.task.manager.model.dto.UpdateTaskDTO;
import github.cainamott.task.manager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TaskService {

    TaskRepository repository;

    TaskMapper mapper;

    public TaskService(TaskRepository repository, TaskMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    //Criar uma task
    public TaskDTO createTask(CreateTaskDTO dto){
        TaskModel task = TaskModel.builder()
                .id(UUID.randomUUID())
                .title(dto.title())
                .priority(dto.priority())
                .done(false)
                .build();
        System.out.println(task.toString());
        return mapper.toDto(repository.save(task));

    }

    public List<TaskDTO> getAllTasks() {
        System.out.println("Chegou na getAllTasks da service");
        return repository.findAll()
                .stream()
                .map(task -> mapper.toDto(task)) // ou .map(task -> mapper.toDto(task))
                .toList();
    }

    public TaskDTO updateTask(UUID id, UpdateTaskDTO dto){
        TaskModel task = repository.findById(id).orElseThrow();
        if(dto.title() != null) task.setTitle(dto.title());
        if(dto.priority() != null) task.setPriority(dto.priority());
        if(dto.done() != null) task.setDone(dto.done());
        return mapper.toDto(repository.save(task));
    }

    public void deleteTask(UUID id){
        TaskModel task = repository.findById(id).orElseThrow();
        repository.delete(task);
    }

}
