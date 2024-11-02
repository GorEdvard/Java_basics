package src;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

  public static void main(String[] args) {
    Dimensions boxDimensions = new Dimensions(5.0, 3.0, 2.0);
    Info info = new Info("Ленина 10", boxDimensions, 10);

    Info updatedInfo1 = info.newDeliveryAddress("Садовая 10");
    Info updatedInfo2 = info.withNewDimensions(
        new Dimensions(4.3, 2.2, 3.5));
    Info updatedInfo3 = info.newWeight(10.5);

    System.out.println("Оригинальный груз: ");
    System.out.println("Адрес: " + info.getDeliveryAddress());
    System.out.println(
        "Габариты: " + info.getDimensions().calculateVolume() + " Кубических единиц");
    System.out.println("Вес: " + +info.getWeight() + " Кг.");

    System.out.println("\nКопия с изменённым адресом: ");
    System.out.println("Адрес: " + updatedInfo1.getDeliveryAddress());
    System.out.println(
        "Габариты: " + updatedInfo1.getDimensions().calculateVolume() + " Кубических единиц");
    System.out.println("Вес: " + updatedInfo1.getWeight() + "Кг.");

    System.out.println("\nКопия с изменёнными габаритами: ");
    System.out.println("Адрес: " + updatedInfo2.getDeliveryAddress());
    System.out.println(
        "Габариты: " + updatedInfo2.getDimensions().calculateVolume() + " Кубических единиц");
    System.out.println("Вес: " + updatedInfo2.getWeight() + "Кг.");

    System.out.println("\nКопия с изменённым весом: ");
    System.out.println("Адрес: " + updatedInfo3.getDeliveryAddress());
    System.out.println(
        "Габариты: " + updatedInfo3.getDimensions().calculateVolume() + " Кубических единиц");
    System.out.println("Вес: " + updatedInfo3.getWeight() + "Кг.");

//    Elevator elevator = new Elevator(-3, 26);
//    while (true) {
//      System.out.println("Ваш этаж: " + elevator.getCurentFloor());
//      int floor = new Scanner(System.in).nextInt();
//      elevator.move(floor);
//
  }
}