public class Account {
    private long money;
    private String accNumber;
    private boolean isBlocked = false;

    public Account(String accNumber, long money) {
        this.accNumber = accNumber;
        this.money = money;
    }

    public synchronized long getMoney() {
        return money;
    }

    public synchronized void deposit(long amount) {
        money += amount;
    }

    public synchronized void withdraw(long amount) {
        money -= amount;
    }

    public String getAccNumber() {
        return accNumber;
    }

    public synchronized boolean isBlocked() {
        return isBlocked;
    }

    public synchronized void block() {
        isBlocked = true;
    }
}

