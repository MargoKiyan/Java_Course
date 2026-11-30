import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
public class StudentAccount {
    private volatile int balance;
    private static final VarHandle BALANCE;
    static {
        try {
            BALANCE = MethodHandles.lookup().findVarHandle(
                StudentAccount.class, "balance", int.class);
        } catch (ReflectiveOperationException ex) {
            throw new ExceptionInInitializerError(ex);
        }
    }
    public void deposit(int amount) {
        if (amount <= 0) throw new IllegalArgumentException();
        BALANCE.getAndAdd(this, amount);
    }
    public int getBalance() {
        return (int) BALANCE.getVolatile(this);
    }
}
