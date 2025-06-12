import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        File srcDir = new File("C:\\Users\\Gor\\OneDrive\\Рабочий стол\\src");
        File dstDir = new File("C:\\Users\\Gor\\OneDrive\\Рабочий стол\\img");


        if (!srcDir.exists() || !srcDir.isDirectory()) {
            System.err.println("Source folder does not exist or is not a directory: " + srcDir.getAbsolutePath());
            return;
        }

        if (!dstDir.exists()) {
            boolean created = dstDir.mkdirs();
            if (!created) {
                System.err.println("Failed to create destination directory: " + dstDir.getAbsolutePath());
                return;
            }
        }

        ImageProcessor processor = new ImageProcessor();
        processor.resizeImages(srcDir, dstDir, 300);
    }
}
