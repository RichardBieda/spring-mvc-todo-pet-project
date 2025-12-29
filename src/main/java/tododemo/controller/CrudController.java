package tododemo.controller;

import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tododemo.model.Task;
import tododemo.model.service.TaskService;

@RestController
@RequestMapping("/tasks")
public class CrudController {
  private final TaskService taskService;

  public CrudController(TaskService taskService) {
    this.taskService = taskService;
  }

  @PostMapping
  public ResponseEntity<Task> createTask(@RequestBody Task task) {
    Task createdTask = taskService.create(task);
    return ResponseEntity.created(URI.create("/tasks/" + createdTask.getId()))
        .body(createdTask);
  }
}
