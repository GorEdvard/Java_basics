import redis.clients.jedis.Jedis;

import java.util.List;
import java.util.Random;

public class DatingSiteSimulator {

  private static final String QUEUE_KEY = "userQueue";
  private static final int TOTAL_USERS = 20;

  public static void main(String[] args) {
    try (Jedis jedis = new Jedis("localhost", 6379)) {

      if (jedis.llen(QUEUE_KEY) == 0) {
        for (int i = 1; i <= TOTAL_USERS; i++) {
          jedis.rpush(QUEUE_KEY, String.valueOf(i));
        }
      }

      Random random = new Random();

      while (true) {

        String userId = jedis.lpop(QUEUE_KEY);
        if (userId != null) {
          System.out.println("Показывается пользователь: " + userId);


          jedis.rpush(QUEUE_KEY, userId);
        }


        if (random.nextInt(10) == 0) {
          List<String> allUsers = jedis.lrange(QUEUE_KEY, 0, -1);
          if (!allUsers.isEmpty()) {
            int randIndex = random.nextInt(allUsers.size());
            String payingUser = allUsers.get(randIndex);
            jedis.lrem(QUEUE_KEY, 1, payingUser);
            jedis.lpush(QUEUE_KEY, payingUser);
            System.out.println("Пользователь " + payingUser + " оплатил продвижение в начало!");
          }
        }

        Thread.sleep(1000);
      }
    } catch (InterruptedException e) {
      System.err.println("Программа прервана.");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
