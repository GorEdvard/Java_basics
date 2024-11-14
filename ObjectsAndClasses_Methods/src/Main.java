public class Main {
    public static void main(String[] args) {
        Basket basket = new Basket(1000000);
        basket.add("Хлеб", 100, 1);
        basket.add("Вода", 100, 1);

        Basket basket1 = new Basket();
        basket1.add("Сок", 100, 2);

        System.out.println();
        basket.print("Корзина 1: ");
        basket1.print("Корзина 2: ");

        Basket.printSummary();







//        Arithmetic arithmetic = new Arithmetic(20, 50);
//        arithmetic.printInfo();
    }
}
