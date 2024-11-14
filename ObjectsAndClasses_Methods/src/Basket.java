public class Basket {

    private String items = "";
    private int totalPrice = 0;
    private int limit;
    private double totalWeight = 0;

    private static double totalCost = 0;
    private static int totalQuantity = 0;
    private static int totalBasket = 0;


    public Basket() {
        totalBasket = totalBasket + 1;
        items = "Список товаров:";
        this.limit = 1000000;
    }

    public Basket(int limit) {
        this();
        this.limit = limit;
    }

    public Basket(String items, int totalPrice) {
        this();
        this.items = this.items + items;
        this.totalPrice = totalPrice;
    }
    public static double getAveragePrice() {
        if (totalQuantity == 0 ) return 0;
        return totalCost / totalQuantity;
    }
    public static double getAverageBasketCost() {
        if (totalBasket == 0) return 0;
        return totalCost / totalBasket;
    }

    public static double getTotalCost() {
        return totalCost;
    }

    public static int getTotalQuantity() {
        return totalQuantity;
    }
    public void add(String name, int price) {
        add(name, price,1, 0);
    }
    public void add(String name, int price, int quantity) {
        add(name, price,quantity, 0);
    }
    public void add(String name, int price, int quantity, double weight) {
        if (contains(name)) {
            System.out.println("Ошибка: Товар уже добавлен.");
            return;
        }

        if (totalPrice + quantity * price > limit) {
            System.out.println("Ошибка: Превышен лимит стоимости корзины.");
            return;
        }

        items = items + "\n" + name + " - " +
            quantity * price  + " Руб. " + ((weight > 0) ? weight + " Kg. " : "");
        totalPrice = totalPrice + quantity * price;
        totalWeight = totalWeight + quantity * weight;
        totalCost = totalCost + quantity * price;
        totalQuantity = totalQuantity + quantity;
    }

    public void clear() {
        items = "";
        totalPrice = 0;
        totalWeight = 0;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public boolean contains(String name) {
        return items.contains(name);
    }

    public void print(String title) {
        System.out.println(title);
        if (items.isEmpty()) {
            System.out.println("Корзина пуста");
        } else {
            System.out.println(items);
            System.out.println("Общая стоимость текущей корзины: " + totalPrice + " Руб.");
            System.out.println();
        }
    }
    public static void printSummary() {
        System.out.println("Общая стоимость всех корзин: " + totalCost + " Руб.");
        System.out.println("Общее количество всех товаров: " + totalQuantity + " шт.");
        System.out.println("Общее количество корзин: " + totalBasket);
        System.out.println("Средняя стоимость одного товара: " + getAveragePrice() + " Руб.");
        System.out.println("Средняя стоимость одной корзины: " + getAverageBasketCost() + " Руб.");
    }
}
