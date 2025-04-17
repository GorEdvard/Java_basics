package parser;

import model.Station;
import com.opencsv.CSVReader;

import java.io.FileReader;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvFileParser {
  public List<Station> parseCsvFile(Path path) {
    List<Station> stations = new ArrayList<>();

    try (CSVReader reader = new CSVReader(new FileReader(path.toFile()))) {
      String[] line;
      reader.readNext(); // skip header

      while ((line = reader.readNext()) != null) {
        String name = line[0];
        String depthStr = line[1];

        Station station = new Station(name, null);
        if (!depthStr.isEmpty()) {
          station.setDepth(Double.parseDouble(depthStr));
        }

        stations.add(station);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }

    return stations;
  }
}
