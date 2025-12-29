package tododemo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
  private int id;
  private String title;
  private String description;
  private boolean done;
  private Payment reward;

  public Task(int id, String title, String description) {
    this(id, title, description, false, new Payment(0, "USD"));
  }

  private Task(String title, String description) {
    this(0, title, description);
  }
}
