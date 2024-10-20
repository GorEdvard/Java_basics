public class Arithmetic {
    private int a;
    private int b;


    public Arithmetic(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public int add() {
        return a + b;
    }

    public int multiply() {
        return a * b;
    }
    public int max() {
        if (a > b) {
            return a;
        }
        return b;
    }

    public int min() {
        if (b < a) {
            return b;
        }
        return a;
    }

    public void printInfo() {
        System.out.println("Сумма чисел: " + add());
        System.out.println("Произведения чисел: " + multiply());
        System.out.println("Максимальное из двух чисел: " + max());
        System.out.println("Минимальное из двух чисел: " + min());
        System.out.println();
    }
}
