import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import javax.imageio.ImageIO;
import org.imgscalr.Scalr;

public class ImageProcessor {

  private static final int THREAD_COUNT = Runtime.getRuntime().availableProcessors();
  public static final String JPG = ".jpg";
  public static final String PNG = ".png";

  public void resizeImages(File srcDir, File dstDir, int targetWidth) {
    if (!srcDir.exists() || !srcDir.isDirectory()) {
      System.err.println("Source directory does not exist or is not a directory: " + srcDir.getAbsolutePath());
      return;
    }

    if (!dstDir.exists()) {
      if (!dstDir.mkdirs()) {
        System.err.println("Failed to create destination directory: " + dstDir.getAbsolutePath());
        return;
      }
    }

    // Фильтруем только .jpg и .png
    File[] files = srcDir.listFiles((dir, name) ->
        name.toLowerCase().endsWith(JPG) || name.toLowerCase().endsWith(PNG)
    );

    if (files == null || files.length == 0) {
      System.out.println("No images found in " + srcDir.getAbsolutePath());
      return;
    }

    ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);

    for (File file : files) {
      executor.submit(() -> {
        try {
          resize(dstDir, targetWidth, file);
        } catch (IOException e) {
          System.err.println("Error processing file: " + file.getName());
          e.printStackTrace();
        }
      });
    }

    executor.shutdown();

    try {
      executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
    } catch (InterruptedException e) {
      System.err.println("Executor service was interrupted: " + e.getMessage());
      e.printStackTrace();
    }

    System.out.println("All images processed.");
  }

  private static void resize(File dstDir, int targetWidth, File file) throws IOException {
    BufferedImage original = ImageIO.read(file);
    if (original == null) {
      System.err.println("Failed to read image: " + file.getAbsolutePath());
      return;
    }

    int targetHeight = (int) Math.round(
        original.getHeight() / (original.getWidth() / (double) targetWidth)
    );

    BufferedImage resized = Scalr.resize(original, Scalr.Method.QUALITY, targetWidth, targetHeight);

    String uniqueName = UUID.randomUUID() + "_" + file.getName();
    File outputFile = new File(dstDir, "resized_" + uniqueName);
    ImageIO.write(resized, "jpg", outputFile);

    System.out.println("Processed: " + outputFile.getAbsolutePath());

    original.flush();
    resized.flush();
  }
}
