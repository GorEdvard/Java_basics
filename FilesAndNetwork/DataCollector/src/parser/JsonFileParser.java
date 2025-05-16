package parser;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Station;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class JsonFileParser {
  public List<Station> parseJsonFile(Path filePath) {
    List<Station> stations = new ArrayList<>();
    ObjectMapper mapper = new ObjectMapper();

    try {
      JsonNode root = mapper.readTree(filePath.toFile());
      for (JsonNode node : root) {
        String name = node.get("station_name").asText();
        String date = node.has("date") ? node.get("date").asText() : null;

        Station station = new Station(name, null);
        station.setDate(date);

        stations.add(station);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }

    return stations;
  }
}


