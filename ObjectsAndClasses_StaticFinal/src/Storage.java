public class Storage {
  public enum Type {HDD, SDD}

  private final Type type;
  private final int capacity;
  private final double weight;

  public Storage(Type type, int capacity, double weight) {
    this.type = type;
    this.capacity = capacity;
    this.weight = weight;
  }

  public Type getType() {
    return type;
  }

  public int getCapacity() {
    return capacity;
  }

  public double getWeight() {
    return weight;
  }
  public String toString() {
    return "Storage { " +
        "type - " + type +
        ", capacity - " + capacity + "GB" +
        ", weight - " + weight + " g. }";
  }
}
