import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import model.Line;
import model.Station;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class DataAggregator {

  private List<Station> stations = new ArrayList<>();
  private List<Line> lines = new ArrayList<>();

  public void addStations(List<Station> stations) {
    this.stations.addAll(stations);
  }

  public void addLines(List<Line> lines) {
    this.lines.addAll(lines);
  }

  public void writeToJson() {
    ObjectMapper mapper = new ObjectMapper();

    try {
      Map<String, List<String>> stationMap = new HashMap<>();
      for (Station station : stations) {
        stationMap.computeIfAbsent(station.getLine(), k -> new ArrayList<>()).add(station.getName());
      }

      List<Map<String, Object>> linesList = new ArrayList<>();
      for (Line line : lines) {
        Map<String, Object> lineObj = new HashMap<>();
        lineObj.put("number", line.getNumber());
        lineObj.put("name", line.getName());
        linesList.add(lineObj);
      }

      ObjectNode root = mapper.createObjectNode();
      root.putPOJO("stations", stationMap);
      root.putPOJO("lines", linesList);

      mapper.writerWithDefaultPrettyPrinter().writeValue(new File("map.json"), root);

      Map<String, Object> stationListJson = new HashMap<>();
      stationListJson.put("stations", stations);

      mapper.writerWithDefaultPrettyPrinter().writeValue(new File("stations.json"), stationListJson);

      System.out.println("✅ JSON файлы записаны!");

    } catch (IOException e) {
      e.printStackTrace();
      System.out.println("Ошибка записи JSON файлов!");
    }
  }
}
