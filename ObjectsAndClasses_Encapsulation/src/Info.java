package src;

public class Info {

  private final Dimensions dimensions;
  private final double weight;
  private final String deliveryAddress;
  private final boolean property;
  private final int registrationNumber;
  private final boolean fragile;

  public Info(String deliveryAddress, Dimensions dimensions, double weight) {
    this.deliveryAddress = deliveryAddress;
    this.dimensions = dimensions;
    this.weight = weight;
    this.property = isProperty();
    this.registrationNumber = getRegistrationNumber();
    this.fragile = isFragile();
  }

  public Info newDeliveryAddress(String newAddress) {
    return new Info(newAddress, this.dimensions, this.weight);
  }

  public Info withNewDimensions(Dimensions newDimensions) {
    return new Info(this.deliveryAddress, newDimensions, this.weight);
  }

  public Info newWeight(double newWeight) {
    return new Info(this.deliveryAddress, this.dimensions, newWeight);
  }

  public Dimensions getDimensions() {
    return dimensions;
  }

  public double getWeight() {
    return weight;
  }

  public String getDeliveryAddress() {
    return deliveryAddress;
  }

  public boolean isProperty() {
    return property;
  }

  public int getRegistrationNumber() {
    return registrationNumber;
  }

  public boolean isFragile() {
    return fragile;
  }
}
