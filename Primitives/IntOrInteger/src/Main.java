public class Main {
    public static void main(String[] args) {
        Container container = new Container();
        container.addCount(5672);
        System.out.println(container.getCount());

        // TODO: ниже напишите код для выполнения задания:
        //  С помощью цикла и преобразования чисел в символы найдите все коды
        //  букв русского алфавита — заглавных и строчных, в том числе буквы Ё.

        System.out.println("Заглавные буквы русского алфавита: ");
        for (int i = 'А'; i <= 'Я'; i++) {
            char c = (char) i;
            System.out.println(i + " -  " + c);
        }
        System.out.println((int) +'Ё' + " - " + " Ё ");
        System.out.println();

        System.out.println("Строчные буквы русского алфавита: ");
        for (int x = 'а'; x <= 'я'; x++) {
            char y = (char) x;
            System.out.println(x + " - " + y);
        }
        System.out.println((int) + 'ё' + " - " + "ё");
    }
}
