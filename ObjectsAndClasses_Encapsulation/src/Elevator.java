package src;

public class Elevator {
  private int curentFloor = 1;
  private final int minFloor;
  private final int maxFloor;

  public Elevator(int minFloor, int maxFloor) {
    this.minFloor = minFloor;
    this.maxFloor = maxFloor;
  }
  public int getCurentFloor() {
    return curentFloor;
  }
  public void moveDown() {
    curentFloor = curentFloor > minFloor ? curentFloor - 1 : curentFloor;
    System.out.println("Лифт спускается на этаж " + curentFloor);
  }
  public void moveUp() {
    curentFloor = curentFloor < maxFloor ? curentFloor + 1 : curentFloor;
    System.out.println("Лифт поднимается на этаж " + curentFloor);
  }
  public void move(int floor) {
    if(floor < minFloor || floor > maxFloor) {
      System.out.println("Ошибка: Этаж не существует");
      return;
    }
    while (curentFloor < floor) {
      moveUp();
    }
    while (curentFloor > floor) {
      moveDown();
    }
  }
}
