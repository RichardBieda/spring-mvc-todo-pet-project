package tododemo.model.service;

import tododemo.model.Task;

public interface TaskService {
  Task create(Task task);
  Task findById(int id);
  boolean deleteTaskById(int id);
  Task editTask(int id, boolean done);
  Task setTask(int id, Task task);
  Iterable<Task> getAll();
}
