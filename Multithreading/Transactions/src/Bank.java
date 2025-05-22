import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

public class Bank {

    private final Map<String, Account> accounts = new ConcurrentHashMap<>();
    private final Random random = new Random();

    public void addAccount(Account account) {
        accounts.put(account.getAccNumber(), account);
    }

    public synchronized boolean isFraud(String fromAccountNum, String toAccountNum, long amount)
        throws InterruptedException {
        Thread.sleep(1000);
        return random.nextBoolean();
    }

    public void transfer(String fromAccountNum, String toAccountNum, long amount) {
        if (fromAccountNum.equals(toAccountNum)) return;

        Account from = accounts.get(fromAccountNum);
        Account to = accounts.get(toAccountNum);

        Account firstLock = from.hashCode() < to.hashCode() ? from : to;
        Account secondLock = from.hashCode() < to.hashCode() ? to : from;

        synchronized (firstLock) {
            synchronized (secondLock) {
                if (from.isBlocked() || to.isBlocked()) {
                    System.out.println("Transaction aborted: one of the accounts is blocked.");
                    return;
                }

                if (from.getMoney() < amount) {
                    System.out.println("Not enough funds.");
                    return;
                }

                from.withdraw(amount);
                to.deposit(amount);
                System.out.printf("Transferred %d from %s to %s%n", amount, fromAccountNum, toAccountNum);

                if (amount > 50000) {
                    try {
                        if (isFraud(fromAccountNum, toAccountNum, amount)) {
                            from.block();
                            to.block();
                            System.out.println("Fraud detected! Accounts blocked.");
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public long getBalance(String accountNum) {
        Account acc = accounts.get(accountNum);
        if (acc == null) return 0;
        synchronized (acc) {
            return acc.getMoney();
        }
    }

    public long getSumAllAccounts() {
        long sum = 0;
        for (Account acc : accounts.values()) {
            synchronized (acc) {
                sum += acc.getMoney();
            }
        }
        return sum;
    }
}
