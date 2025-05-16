package parser;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import model.Line;
import model.Station;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MetroHtmlParser {

  public Document fetchHtml(String url) throws IOException {
    return Jsoup.connect(url).get();
  }

  public List<Line> parseLines(Document doc) {
    List<Line> lines = new ArrayList<>();
    Elements lineElements = doc.select(".js-metro-line");
    for (Element el : lineElements) {
      String name = el.text();
      String number = el.attr("data-line");
      lines.add(new Line(name, number));
    }
    return lines;
  }

  public List<Station> parseStations(Document doc) {
    List<Station> stations = new ArrayList<>();
    Elements lines = doc.select("div.js-metro-stations");

    for (Element line : lines) {
      String lineNumber = line.attr("data-line");
      Elements stationElements = line.select("span.name");

      for (Element stationElement : stationElements) {
        String stationName = stationElement.text();
        stations.add(new Station(stationName, lineNumber));
      }
    }

    return stations;
  }
}


