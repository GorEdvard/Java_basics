public class Basket {

    private static int count = 0;
    private String items = "";
    private int totalPrice = 0;
    private int limit;
    private double totalWeight = 0;

    private static double totalCost = 0;
    private static int totalQuantity = 0;
    private static int totalBasket = 0;


    public Basket() {
        totalBasket = totalBasket + 1;
        increaseCount(1);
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

    public static void increaseCount(int count) {
        Basket.count = Basket.count + count;
    }
    public void add(String name, int price) {
        add(name, price,count);
    }
    public void add(String name, int price, int count) {
        add(name, price, count, 0);
    }
    public void add(String name, int price, int quantity, double weight) {
        boolean error = false;
        if (contains(name)) {
            error = true;
        }

        if (totalPrice + quantity * price >= limit) {
            error = true;
        }

        if (error) {
            System.out.println("Error occured :(");
            return;
        }
        items = items + "\n" + name + " - " +
            count + " шт. - " + price + " Руб. " + ((weight > 0) ? weight + " Kg. " : "");
        totalPrice = totalPrice + quantity * price;
        totalWeight = totalWeight + quantity * weight;
        totalCost = totalCost + quantity * price;
        totalQuantity = totalQuantity + quantity;
    }

    public void clear() {
        items = "";
        totalPrice = 0;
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
        }
    }
}
