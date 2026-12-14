package encapsulation;

import lombok.Getter;

@Getter
public class BankAccount {

  private String owner;
  private double balance;

  public BankAccount(String owner, double balance) {
    this.owner = owner;
    this.balance = balance;
  }

  public void deposit(double amount) {
    if (amount < 0) {
      throw new IllegalArgumentException("Deposit amount must not be negative");
    }
    balance += amount;
  }

  public void withdraw(double amount) {
    if (amount < 0) {
      throw new IllegalArgumentException("Withdrawal amount must not be negative");
    }
    balance -= amount;
  }
}
