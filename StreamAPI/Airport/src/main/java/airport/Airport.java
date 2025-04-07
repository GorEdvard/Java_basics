package airport;

import java.util.ArrayList;
import java.util.List;

public class Airport {
  private List<Terminal> terminals;

  private static Airport instance = new Airport();

  private Airport() {
    terminals = new ArrayList<>();
  }

  public static Airport getInstance() {
    return instance;
  }

  public List<Terminal> getTerminals() {
    return terminals;
  }

  public void addTerminal(Terminal terminal) {
    terminals.add(terminal);
  }
}
