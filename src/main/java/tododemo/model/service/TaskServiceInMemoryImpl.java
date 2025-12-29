package tododemo.model.service;

import org.springframework.stereotype.Service;
import tododemo.model.Task;

import java.util.HashMap;
import java.util.Map;

@Service
public class TaskServiceInMemoryImpl implements TaskService {
  private final Map<Integer, Task> tasksRepository = new HashMap<>();

  @Override
  public Task create(Task task) {
    Task createdTask = new Task(calculateNextId(), task.getTitle(), task.getDescription());
    persistTask(createdTask);
    return createdTask;
  }

  @Override
  public Task findById(int id) {
    return tasksRepository.get(id);
  }

  private int calculateNextId() {
    return tasksRepository.keySet().stream()
        .reduce(1, (acc, nextElement) -> nextElement >= acc ? nextElement + 1: acc);
  }

  private void persistTask(Task task) {
    tasksRepository.put(task.getId(), task);
  }
}
