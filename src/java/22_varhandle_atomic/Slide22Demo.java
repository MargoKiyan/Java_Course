// Демонстраційний адаптер; оригінал у src/listings.

public class Slide22Demo {

    public static void main(String[] args) throws Throwable {
        StudentAccount account = new StudentAccount();
        account.deposit(50);
        account.deposit(25);
        System.out.println("balance=" + account.getBalance());
    }
}
