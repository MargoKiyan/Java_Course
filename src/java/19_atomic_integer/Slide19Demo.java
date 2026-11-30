// Демонстраційний адаптер; оригінал у src/listings.

public class Slide19Demo {

    public static void main(String[] args) throws Throwable {
        AtomicAccount account = new AtomicAccount(100);
        account.deposit(50);
        System.out.println("balance=" + account.getBalance());
    }
}
