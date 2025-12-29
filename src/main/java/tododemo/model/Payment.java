package tododemo.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Payment {
  private double amount;
  private String currency;

  public Payment(double amount, String currency) {
    this.amount = amount;
    this.currency = currency;
  }

  @JsonCreator
  public static Payment fromString(String value) {
    String[] parts = value.split(",");
    String currency = parts[0].trim();
    double amount = Double.parseDouble(parts[1].trim());
    return new Payment(amount, currency);
  }
}
