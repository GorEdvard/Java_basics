public class Main {

    public static void main(String[] args) {
        Basket basket = new Basket(1000000);
        basket.add("Sugar", 70, 3, 1.5);
        basket.add("Milk", 40, 7, 0.75);
        basket.add("Bread", 55, 5);
        basket.add("Water", 28);
        basket.print("");


        Arithmetic arithmetic = new Arithmetic(20, 50);
        arithmetic.printInfo();
    }
}
