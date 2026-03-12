package github.cainamott.task.manager.controller;

import github.cainamott.task.manager.model.dto.CreateTaskDTO;
import github.cainamott.task.manager.model.dto.TaskDTO;
import github.cainamott.task.manager.model.dto.UpdateTaskDTO;
import github.cainamott.task.manager.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskDTO> createTask(@RequestBody CreateTaskDTO dto){
        taskService.createTask(dto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping("{id}")
    public ResponseEntity<TaskDTO> updateTask(
            @PathVariable UUID id,
            @RequestBody UpdateTaskDTO dto) {
        return ResponseEntity.ok(taskService.updateTask(id, dto));
    }

    @DeleteMapping("{id}")
    public ResponseEntity deleteTask(@PathVariable UUID id){
        taskService.deleteTask(id);
        return new ResponseEntity(HttpStatus.ACCEPTED);
    }

    @GetMapping
    public ResponseEntity<List<TaskDTO>> getAllTasks(){
        System.out.println("Chegou na controler");
        return ResponseEntity.ok(taskService.getAllTasks());
    }
}
