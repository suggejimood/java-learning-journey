package ionio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class Trees {

    public static List<Path> findByExtension(Path dir, String ext) throws IOException {
        try (Stream<Path> paths = Files.walk(dir)) {
            return paths.filter(Files::isRegularFile)
                    .filter(p -> PathTools.extension(p).equals(ext))
                    .sorted()
                    .toList();
        }
    }

    public static long totalSize(Path dir) throws IOException {
        try (Stream<Path> paths = Files.walk(dir)) {
            long total = 0;

            for (Path path : paths.filter(Files::isRegularFile).toList()) {
                total += Files.size(path);
            }
            
            return total;
        }
    }
}
