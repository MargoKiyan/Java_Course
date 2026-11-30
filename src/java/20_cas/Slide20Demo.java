// Демонстраційний адаптер; оригінал у src/listings.

public class Slide20Demo {

    public static void main(String[] args) throws Throwable {
        AccountWithCas account = new AccountWithCas(100);
        System.out.println("withdraw(40)=" + account.withdraw(40));
        System.out.println("balance=" + account.getBalance());
        System.out.println("withdraw(100)=" + account.withdraw(100));
        System.out.println("balance=" + account.getBalance());
    }
}
