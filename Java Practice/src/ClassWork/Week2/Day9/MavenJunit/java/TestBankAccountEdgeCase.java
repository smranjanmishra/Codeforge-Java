import ClassWork.Week2.Day9.MavenJunit.test.BankAccount;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestBankAccountEdgeCase {
    @Test
    void testWithdrawExactBalance() {
        BankAccount account = new BankAccount(100.00);
        account.withdraw(100.00);
        assertEquals(0.0, account.getBalance());
    }
}
