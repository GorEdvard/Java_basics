package model;

public class Station {
  private String name;
  private String line;
  private String date;
  private Double depth;
  private Boolean hasConnection;

  public Station(String name, String line) {
    this.name = name;
    this.line = line;
  }

  public Station() {}

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getLine() { return line; }
  public void setLine(String line) { this.line = line; }

  public String getDate() { return date; }
  public void setDate(String date) { this.date = date; }

  public Double getDepth() { return depth; }
  public void setDepth(Double depth) { this.depth = depth; }

  public Boolean getHasConnection() { return hasConnection; }
  public void setHasConnection(Boolean hasConnection) { this.hasConnection = hasConnection; }

  @Override
  public String toString() {
    return "Station{name='" + name + "', line='" + line + "', date='" + date +
        "', depth=" + depth + ", hasConnection=" + hasConnection + "}";
  }
}