import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Loader {
    private static final char[] LETTERS = {'А', 'В', 'Е', 'К', 'М', 'Н', 'О', 'Р', 'С', 'Т', 'У', 'Х'};

    public static void main(String[] args) throws InterruptedException {
        long start = System.currentTimeMillis();

        File dir = new File("res");
        if (!dir.exists()) {
            dir.mkdirs();
        }

        int threadCount = 4;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        for (int i = 0; i < threadCount; i++) {
            int threadIndex = i;
            executor.submit(() -> {
                try {
                    generateNumbers(threadIndex, threadCount);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
        }

        executor.shutdown();
        while (!executor.isTerminated()) {
            Thread.sleep(100);
        }

        long end = System.currentTimeMillis();
        System.out.println("Готово! Время выполнения: " + (end - start) + " ms");
    }

    public static void generateNumbers(int threadIndex, int threadCount) throws IOException {
        int regionCode = 199;
        String fileName = "res/numbers_199_part" + threadIndex + ".txt";
        try (BufferedOutputStream writer = new BufferedOutputStream(new FileOutputStream(fileName))) {

            for (int number = 1; number < 1000; number++) {
                for (int i = 0; i < LETTERS.length; i++) {
                    if (i % threadCount != threadIndex)
                        continue;

                    char firstLetter = LETTERS[i];
                    for (char secondLetter : LETTERS) {
                        for (char thirdLetter : LETTERS) {
                            StringBuilder carNumber = new StringBuilder();
                            carNumber.append(firstLetter)
                                .append(padNumber(number, 3))
                                .append(secondLetter)
                                .append(thirdLetter)
                                .append(padNumber(regionCode, 2))
                                .append('\n');
                            writer.write(carNumber.toString().getBytes());
                        }
                    }
                }
            }
        }

        System.out.println("Поток " + threadIndex + " завершил запись в файл: " + fileName);
    }

    public static String padNumber(int number, int length) {
        String numStr = Integer.toString(number);
        int padSize = length - numStr.length();
        if (padSize <= 0) return numStr;

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < padSize; i++) {
            sb.append('0');
        }
        sb.append(numStr);
        return sb.toString();
    }
}
