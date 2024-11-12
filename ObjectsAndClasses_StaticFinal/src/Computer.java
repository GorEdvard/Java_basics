public class Computer {
  private final String vendor; // производитель
  private final String name;

  private Processor processor;
  private RAM ram;
  private Storage storage;
  private Display display;
  private Keyboard keyboard;

  public Computer(String vendor, String name) {
    this.vendor = vendor;
    this.name = name;
  }
  public void setProcessor(Processor processor) {
    this.processor = processor;
  }
  public void setRAM(RAM ram) {
    this.ram = ram;
  }
  public void setStorage(Storage storage) {
    this.storage = storage;
  }
  public void setDisplay(Display display) {
    this.display = display;
  }
  public void setKeyboard(Keyboard keyboard) {
    this.keyboard = keyboard;
  }
  public double calculateTotalWeight() {
    double totalWeight = 0;
    if (processor != null) totalWeight = totalWeight + processor.getWeight();
    if (ram != null) totalWeight = totalWeight + ram.getWeight();
    if (storage != null) totalWeight = totalWeight + storage.getWeight();
    if (display != null) totalWeight = totalWeight + display.getWeight();
    if (keyboard != null) totalWeight = totalWeight + keyboard.getWeight();
    return totalWeight;
  }

  public String getVendor() {
    return vendor;
  }
  public String getName() {
    return name;
  }

  public Processor getProcessor() {
    return processor;
  }

  public RAM getRam() {
    return ram;
  }

  public Storage getStorage() {
    return storage;
  }

  public Display getDisplay() {
    return display;
  }

  public Keyboard getKeyboard() {
    return keyboard;
  }
  public String toString() {
    return "Computer: " + "\n" + "vendor - " + vendor + " , " +  "\n" +
        "Name - " + name + " , " + "\n" +
         processor + " , " + "\n" +
         ram + " , " + "\n" +
         storage + " , " + "\n" +
         display + " , " + "\n" +
         keyboard + " , " + "\n" +
        "totalWeight - " + calculateTotalWeight() + " grams ";
  }
}
