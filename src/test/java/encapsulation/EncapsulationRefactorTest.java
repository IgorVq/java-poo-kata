package encapsulation;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Encapsulation - Refactoring tests for bank account")
class EncapsulationRefactorTest {

  @Test
  @DisplayName("Field 'owner' should be private")
  void ownerField() throws NoSuchFieldException {
    Field ownerField = BankAccount.class.getDeclaredField("owner");

    assertTrue(Modifier.isPrivate(ownerField.getModifiers()));
  }

  @Test
  @DisplayName("Field 'balance' should be private")
  void balanceField() throws NoSuchFieldException {
    Field balanceField = BankAccount.class.getDeclaredField("balance");

    assertTrue(Modifier.isPrivate(balanceField.getModifiers()));
  }

  @Test
  @DisplayName("getOwner() should be public and return String")
  void getOwnerMethod() throws Exception {
    Method getOwnerMethod = BankAccount.class.getDeclaredMethod("getOwner");

    assertTrue(Modifier.isPublic(getOwnerMethod.getModifiers()));
    assertEquals(String.class, getOwnerMethod.getReturnType());
  }

  @Test
  @DisplayName("getBalance() should be public and return double")
  void getBalanceMethod() throws Exception {
    Method getBalanceMethod = BankAccount.class.getDeclaredMethod("getBalance");

    assertTrue(Modifier.isPublic(getBalanceMethod.getModifiers()));
    assertEquals(double.class, getBalanceMethod.getReturnType());
  }

  @Test
  @DisplayName("No public setter for 'owner' (encapsulation)")
  void setOwnerMethod() {
    try {
      Method setOwnerMethod = BankAccount.class.getDeclaredMethod("setOwner", String.class);
      fail();
    } catch (NoSuchMethodException e) {
    }
  }

  @Test
  @DisplayName("No public setter for 'balance' (encapsulation)")
  void setBalanceMethod() {
    try {
      Method setBalanceMethod = BankAccount.class.getDeclaredMethod("setBalance", double.class);
      fail();
    } catch (NoSuchMethodException e) {
    }
  }

  @Test
  @DisplayName("deposit() should increase the balance by a positive amount")
  void depositShouldIncreaseBalance() throws Exception {
    BankAccount account = new BankAccount("Alice", 100.0);

    account.deposit(50.0);

    assertEquals(150.0, invokeGetBalance(account), 0.001);
  }

  @Test
  @DisplayName("withdraw() should decrease the balance correctly")
  void withdrawShouldLeaveAmount() throws Exception {
    BankAccount account = new BankAccount("Eve", 100.0);

    account.withdraw(100.0);

    assertEquals(0.0, invokeGetBalance(account), 0.001);
  }

  @Test
  @DisplayName("deposit() should reject a negative amount (exception)")
  void depositShouldNotIncreaseBalanceWhenAmountIsNegative() {
    BankAccount account = new BankAccount("Bob", 100.0);

    assertThrows(IllegalArgumentException.class, () -> {
      account.deposit(-50.0);
    });
  }

  @Test
  @DisplayName("withdraw() should reject a negative amount (exception)")
  void withdrawShouldNotLeaveAmountWhenAmountIsNegative() {
    BankAccount account = new BankAccount("Alice", 100.0);

    assertThrows(IllegalArgumentException.class, () -> {
      account.withdraw(-50.0);
    });
  }

  private double invokeGetBalance(BankAccount account) throws Exception {
    Method getBalanceMethod = BankAccount.class.getDeclaredMethod("getBalance");
    return (double) getBalanceMethod.invoke(account);
  }
}
