import java.util.concurrent.atomic.AtomicInteger;
public class AccountWithCas {
    private final AtomicInteger balance;
    public AccountWithCas(int initial) {
        if (initial < 0) throw new IllegalArgumentException();
        balance = new AtomicInteger(initial);
    }
    public boolean withdraw(int amount) {
        if (amount <= 0) throw new IllegalArgumentException();
        int current;
        do {
            current = balance.get();
            if (current < amount) return false;
        } while (!balance.compareAndSet(current, current - amount));
        return true;
    }
    public int getBalance() { return balance.get(); }
}
