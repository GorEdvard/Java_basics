public class Display {
  public enum Type {IPS, TN, VA}

  private final double diagonal;
  private final Type type;
  private final double weight;

  public Display(double diagonal, Type type, double weight) {
    this.diagonal = diagonal;
    this.type = type;
    this.weight = weight;
  }

  public double getDiagonal() {
    return diagonal;
  }

  public Type getType() {
    return type;
  }

  public double getWeight() {
    return weight;
  }
  public String toString() {
    return "Display { " +
        "diagonal - " + diagonal +
        " inches, type - " + type +
        ", weight - " + weight + " g. }";
  }
}
