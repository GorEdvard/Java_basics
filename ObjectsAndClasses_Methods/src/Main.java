public class Main {
    public static void main(String[] args) {
        Basket basket = new Basket(1000000);
        basket.add("Хлеб", 55, 5);
        basket.add("Вода", 28, 2);
        basket.print("Корзина 1: ");
        System.out.println();
        Basket basket1 = new Basket();
        basket1.add("Сок", 15, 2);
        basket1.add("Пудинг", 20,4);
        System.out.println();
        basket1.print("Корзина 2: ");
        System.out.println();
        Basket basket2 = new Basket();
        basket2.add("Чай", 18, 2);
        basket2.add("Кофе", 24, 1);
        basket2.add("Торт", 150, 1);
        System.out.println();
        basket2.print("Корзина 3: ");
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
