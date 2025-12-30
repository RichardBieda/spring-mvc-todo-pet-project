package tododemo.controller;

import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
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
    return ResponseEntity.created(URI.create("/tasks/" + createdTask.getId())).body(createdTask);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Task> getTask(@PathVariable("id") int taskId) {
    Task foundTask = taskService.findById(taskId);
    if (foundTask != null) {
      return ResponseEntity.ok(foundTask);
    }
    return ResponseEntity.notFound().build();
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<?> deleteTask(@PathVariable("id") int taskId) {
    boolean deleted = taskService.deleteTaskById(taskId);
    if (deleted) return ResponseEntity.ok().build();
    return ResponseEntity.noContent().build();
  }

  @PutMapping("/{id}")
  public ResponseEntity<Task> updateTask(@PathVariable("id") int taskId, @RequestBody Task task) {
    // TODO Homework
      Task puttedTask = taskService.setTask(taskId, task);
      if (puttedTask == null) return ResponseEntity.noContent().build();

      return ResponseEntity.ok().body(puttedTask);


    /*
        Response Codes
    201 Created: Returned when a new resource is successfully created.
    200 OK: Returned when an existing resource is successfully updated.
    204 No Content: Indicates that no updated has taken place.
    Body: the updated (or not) task.
         */
  }

  @PatchMapping("/{id},{done}")
  public ResponseEntity<Task> pathTask(@PathVariable("id") int taskId, @PathVariable("done") boolean done) {
    // TODO Homework
      Task editedTask = taskService.editTask(taskId, done);
      if (editedTask == null) return ResponseEntity.noContent().build();

      return ResponseEntity.ok().body(editedTask);
    /*
        Response Codes
    200 OK: Returned when an existing resource is successfully updated.
    204 No Content: the task by the given id doesn't exist.
    Body: the updated (or not) task.
         */
  }

    @GetMapping("/all")
    public ResponseEntity<Iterable<Task>> getAllTask() {
       Iterable<Task> taskList = taskService.getAll();
       return ResponseEntity.ok().body(taskList);
    }
}
