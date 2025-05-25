import java.io.FileWriter;
import java.io.IOException;

import java.util.concurrent.ForkJoinPool;


public class Main {
  public static void main(String[] args) {
    String startUrl = "https://bbc.com";
    String domain = "bbc.com";

    ForkJoinPool pool = new ForkJoinPool();
    LinkParserTask task = new LinkParserTask(startUrl, domain, 0);

    String result = pool.invoke(task);

    try (FileWriter writer = new FileWriter("sitemap.txt")) {
      writer.write(result);
      System.out.println("Список ссылок записан в sitemap.txt");
    } catch (IOException e) {
      System.err.println("Ошибка при записи в файл: " + e.getMessage());
    }
  }
}