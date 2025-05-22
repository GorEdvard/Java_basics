import java.util.Random;


public class Main {
  public static void main(String[] args) throws InterruptedException {
    Bank bank = new Bank();

    for (int i = 0; i < 100; i++) {
      bank.addAccount(new Account("ACC" + i, 100_000));
    }

    long totalBefore = bank.getSumAllAccounts();

    for (int i = 0; i < 10; i++) {
      new Thread(() -> {
        Random random = new Random();
        for (int j = 0; j < 100; j++) {
          String from = "ACC" + random.nextInt(100);
          String to = "ACC" + random.nextInt(100);
          long amount = random.nextInt(100_000);
          bank.transfer(from, to, amount);
        }
      }).start();
    }

    Thread.sleep(5000);

    long totalAfter = bank.getSumAllAccounts();
    System.out.println("Total before: " + totalBefore);
    System.out.println("Total after:  " + totalAfter);
  }
}
