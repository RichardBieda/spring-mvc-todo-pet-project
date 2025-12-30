package tododemo.model.service;

import org.springframework.stereotype.Service;
import tododemo.model.Task;

import java.util.HashMap;
import java.util.Map;

@Service
public class TaskServiceInMemoryImpl implements TaskService {
  private final Map<Integer, Task> tasksRepository = new HashMap<>();

  public TaskServiceInMemoryImpl() {
    // Hardcoded tasks
    tasksRepository.put(1, new Task(1, "Laundry", null));
    tasksRepository.put(2, new Task(2, "Cooking", null));
  }

  @Override
  public Task create(Task task) {
    Task createdTask =
        new Task(
            calculateNextId(),
            task.getTitle(),
            task.getDescription(),
            task.isDone(),
            task.getReward());
    persistTask(createdTask);
    return createdTask;
  }

  @Override
  public Task findById(int id) {
    return tasksRepository.get(id);
  }

  @Override
  public boolean deleteTaskById(int id) {
    Task existingTask = tasksRepository.remove(id);
    return existingTask != null;
  }

    @Override
    public Task editTask(int id, boolean done) {
      if (!tasksRepository.containsKey(id)) return null;
      Task taskToEdit = tasksRepository.get(id);
      taskToEdit.setDone(done);
      return taskToEdit;
    }

    @Override
    public Task setTask(int id, Task setTask) {
        if (!tasksRepository.containsKey(id)) return null;
        persistTask(setTask);
        return setTask;
    }

    @Override
    public Iterable<Task> getAll() {
      return tasksRepository.values();
    }

    private int calculateNextId() {
    return tasksRepository.keySet().stream()
        .reduce(1, (acc, nextElement) -> nextElement >= acc ? nextElement + 1: acc);
  }

  private void persistTask(Task task) {
    tasksRepository.put(task.getId(), task);
  }
}
