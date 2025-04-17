package util;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;

public class FileSearcher {
  public List<Path> findJsonAndCsvFiles(Path directory) {
    List<Path> foundFiles = new ArrayList<>();

    try {
      Files.walkFileTree(directory, new SimpleFileVisitor<Path>() {
        @Override
        public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
          String fileName = file.getFileName().toString().toLowerCase();
          if (fileName.endsWith(".json") || fileName.endsWith(".csv")) {
            foundFiles.add(file);
          }
          return FileVisitResult.CONTINUE;
        }
      });
    } catch (IOException e) {
      e.printStackTrace(); // можно заменить на логирование
    }

    return foundFiles;
  }
}
