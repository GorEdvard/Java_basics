import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.RecursiveTask;

class LinkParserTask extends RecursiveTask<String> {
  private final String url;
  private final String domain;
  private final int depth;
  private static final int MAX_DEPTH = 3;
  private static final Set<String> visitedLinks = new HashSet<>();

  public LinkParserTask(String url, String domain, int depth) {
    this.url = url;
    this.domain = domain;
    this.depth = depth;
  }

  @Override
  protected String compute() {
    if (depth > MAX_DEPTH) {
      return "";
    }

    synchronized (visitedLinks) {
      if (visitedLinks.contains(url)) {
        return "";
      }
      visitedLinks.add(url);
    }

    StringBuilder result = new StringBuilder("\t".repeat(depth) + url + "\n");
    List<LinkParserTask> subTasks = new java.util.ArrayList<>();

    try {
      Thread.sleep(100 + (int) (Math.random() * 50)); // небольшая задержка

      Document doc = Jsoup.connect(url)
          .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/114.0.0.0 Safari/537.36")
          .referrer("https://www.google.com")
          .header("Accept-Language", "en-US,en;q=0.9")
          .timeout(10000)
          .get();

      Elements links = doc.select("a[href]");
      for (Element link : links) {
        String absUrl = link.absUrl("href");
        System.out.println("Found link: " + absUrl);
        if (isValidLink(absUrl)) {
          LinkParserTask task = new LinkParserTask(absUrl, domain, depth + 1);
          task.fork();
          subTasks.add(task);
        }
      }

      for (LinkParserTask task : subTasks) {
        result.append(task.join());
      }
    } catch (Exception e) {
      System.err.println("Ошибка при доступе к " + url + ": " + e.getMessage());
    }

    return result.toString();
  }

  private boolean isValidLink(String link) {
    return (link.contains(domain))
        && !link.contains("#")
        && !link.contains("mailto:")
        && !visitedLinks.contains(link);
  }
}
