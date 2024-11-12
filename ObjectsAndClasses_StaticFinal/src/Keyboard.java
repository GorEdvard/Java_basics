public class Keyboard {
  private final String type;
  private final boolean hasBacklight;
  private final double weight;

  public Keyboard(String type, boolean hasBacklight, double weight) {
    this.type = type;
    this.hasBacklight = hasBacklight;
    this.weight = weight;
  }

  public String getType() {
    return type;
  }

  public boolean isHasBacklight() {
    return hasBacklight;
  }

  public double getWeight() {
    return weight;
  }
  public String toString() {
    return "Keyboard { " +
        "type - '" + type +
        ", hasBacklight - " + hasBacklight +
        ", weight - " + weight + " g. }";
  }
}
