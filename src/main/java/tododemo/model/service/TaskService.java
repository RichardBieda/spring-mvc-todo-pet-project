package tododemo.model.service;

import tododemo.model.Task;

public interface TaskService {
  Task create(Task task);
  Task findById(int id);
  boolean deleteTaskById(int id);
}
