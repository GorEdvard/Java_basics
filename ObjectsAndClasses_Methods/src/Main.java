public class Main {
    public static void main(String[] args) {
        Basket basket = new Basket(1000000);
        basket.add("Хлеб", 100, 1);
        basket.add("Вода", 100, 1);
        basket.print("Корзина 1: ");
        System.out.println();
        Basket basket1 = new Basket();
        basket1.add("Сок", 100, 2);
        basket1.print("Корзина 2: ");
        System.out.println();



        System.out.println("Общая стоимость всех товаров во всех корзинах: " +
            Basket.getTotalCost() + " руб.");
        System.out.println("Общее количество товаров во всех корзинах: " +
            Basket.getTotalQuantity() + " шт. ");
        System.out.println("Средняя цена товара во всех корзинах: " +
            Basket.getAveragePrice() + " руб. ");
        System.out.println("Средняя стоимость корзины: " +
            Basket.getAverageBasketCost() + " руб. ");





//        Arithmetic arithmetic = new Arithmetic(20, 50);
//        arithmetic.printInfo();
    }
}
