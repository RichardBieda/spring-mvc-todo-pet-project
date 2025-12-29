package tododemo.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Task {
  private int id;
  private String title;
  private String description;
  private boolean done;

  public Task(int id, String title, String description, boolean done) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.done = done;
  }

  public Task(int id, String title, String description) {
    this(id, title, description, false);
  }

  private Task(String title, String description) {
    this(0, title, description);
  }
}
