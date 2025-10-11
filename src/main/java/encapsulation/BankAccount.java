package encapsulation;

public class BankAccount {

  public String owner;
  public double balance;

  public BankAccount(String owner, double balance) {}

  public void deposit(double amount) {
    balance += amount;
  }

  public void withdraw(double amount) {
    balance -= amount;
  }
}
