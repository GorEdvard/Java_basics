package airport;

import java.util.ArrayList;
import java.util.List;

public class Terminal {
  private String name;
  private List<Aircraft> parkedAircrafts;

  public Terminal(String name) {
    this.name = name;
    this.parkedAircrafts = new ArrayList<>();
  }

  public String getName() {
    return name;
  }

  public List<Aircraft> getParkedAircrafts() {
    return parkedAircrafts;
  }

  public void addParkedAircraft(Aircraft aircraft) {
    parkedAircrafts.add(aircraft);
  }
}
