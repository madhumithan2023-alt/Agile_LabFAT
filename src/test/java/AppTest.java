import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    void testDeposit() {
        App wallet = new App(100);
        wallet.deposit(50);
        assertEquals(150, wallet.getBalance());
    }

    @Test
    void testWithdraw() {
        App wallet = new App(100);
        wallet.withdraw(40);
        assertEquals(60, wallet.getBalance());
    }

    @Test
    void testWithdrawInsufficientBalance() {
        App wallet = new App(100);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            wallet.withdraw(200);
        });
        assertEquals("Insufficient balance", exception.getMessage());
    }

    @Test
    void testTransfer() {
        App sender = new App(200);
        App receiver = new App(100);

        sender.transfer(receiver, 50);

        assertEquals(150, sender.getBalance());
        assertEquals(150, receiver.getBalance());
    }

    @Test
    void testNegativeDeposit() {
        App wallet = new App(100);
        assertThrows(IllegalArgumentException.class, () -> {
            wallet.deposit(-10);
        });
    }

    @Test
    void testNegativeWithdrawal() {
        App wallet = new App(100);
        assertThrows(IllegalArgumentException.class, () -> {
            wallet.withdraw(-20);
        });
    }
}