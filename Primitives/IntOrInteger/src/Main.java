public class Main {
    public static void main(String[] args) {
        Container container = new Container();
        container.addCount(5672);
        System.out.println(container.getCount());

        // TODO: ниже напишите код для выполнения задания:
        //  С помощью цикла и преобразования чисел в символы найдите все коды
        //  букв русского алфавита — заглавных и строчных, в том числе буквы Ё.

        System.out.println("Заглавные и строчные буквы русского алфавита:  ");
        System.out.println();
        for (int i = 0 ; i <= Character.MAX_VALUE; i++) {
            char c = (char) i;

            if ((c >= 'А' && c <= 'Я') || c == 'Ё' || (c >= 'а' && c <= 'я') || c == 'ё') {
                System.out.println(c + " - " + i);
            }
        }
    }
}
