import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class SingleThreadLoader {
  private static final char[] LETTERS = {'А', 'В', 'Е', 'К', 'М', 'Н', 'О', 'Р', 'С', 'Т', 'У', 'Х'};

  public static void main(String[] args) throws IOException {
    long start = System.currentTimeMillis();

    File dir = new File("res");
    if (!dir.exists()) dir.mkdirs();

    try (FileOutputStream writer = new FileOutputStream("res/numbers_singlethread.txt")) {
      int regionCode = 199;

      for (int number = 1; number < 1000; number++) {
        for (char firstLetter : LETTERS) {
          for (char secondLetter : LETTERS) {
            for (char thirdLetter : LETTERS) {
              String carNumber = firstLetter +
                  padNumber(number, 3) +
                  secondLetter +
                  thirdLetter +
                  padNumber(regionCode, 2) +
                  "\n";
              writer.write(carNumber.getBytes());
            }
          }
        }
      }
    }

    long end = System.currentTimeMillis();
    System.out.println("Однопоточная версия время выполнения: " + (end - start) + " ms");
  }

  private static String padNumber(int number, int length) {
    return String.format("%0" + length + "d", number);
  }
}
