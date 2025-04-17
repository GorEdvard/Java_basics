import model.Line;
import model.Station;
import parser.CsvFileParser;
import parser.JsonFileParser;
import parser.MetroHtmlParser;
import util.FileSearcher;

import org.jsoup.nodes.Document;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Main {
  public static void main(String[] args) {
    try {
      MetroHtmlParser htmlParser = new MetroHtmlParser();
      Document doc = htmlParser.fetchHtml("https://skillbox-java.github.io/");

      List<Line> lines = htmlParser.parseLines(doc);
      List<Station> htmlStations = htmlParser.parseStations(doc);

      FileSearcher fileSearcher = new FileSearcher();
      Path rootFolder = Paths.get("FilesAndNetwork", "DataCollector", "stations-data");

      if (!Files.exists(rootFolder)) {
        Files.createDirectories(rootFolder);
        System.out.println("📁 Папка 'stations-data' была создана: " + rootFolder.toAbsolutePath());
      } else {
        System.out.println("📁 Папка уже существует: " + rootFolder.toAbsolutePath());
      }

      List<Path> dataFiles = fileSearcher.findJsonAndCsvFiles(rootFolder);

      List<Station> jsonStations = new ArrayList<>();
      List<Station> csvStations = new ArrayList<>();

      JsonFileParser jsonParser = new JsonFileParser();
      CsvFileParser csvParser = new CsvFileParser();

      for (Path file : dataFiles) {
        if (file.toString().endsWith(".json")) {
          jsonStations.addAll(jsonParser.parseJsonFile(file));
        } else if (file.toString().endsWith(".csv")) {
          csvStations.addAll(csvParser.parseCsvFile(file));
        }
      }

      DataAggregator aggregator = new DataAggregator();

      aggregator.addLines(lines);
      aggregator.addStations(htmlStations);

      mergeStationData(htmlStations, jsonStations);
      mergeStationData(htmlStations, csvStations);

      aggregator.writeToJson();

      System.out.println("✅ Готово! JSON-файлы сохранены.");

    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  private static void mergeStationData(List<Station> baseStations, List<Station> extraStations) {
    for (Station extra : extraStations) {
      for (Station base : baseStations) {
        if (base.getName().equalsIgnoreCase(extra.getName())) {
          if (extra.getDate() != null) base.setDate(extra.getDate());
          if (extra.getDepth() != null) base.setDepth(extra.getDepth());
          if (extra.getHasConnection() != null) base.setHasConnection(extra.getHasConnection());
        }
      }
    }
  }
}
