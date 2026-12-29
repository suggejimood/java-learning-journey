package ionio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.stream.Stream;

public class TextFiles {

    public static void writeLines(Path p, List<String> lines) throws IOException {
        Files.write(p, lines, StandardCharsets.UTF_8);
    }

    public static void append(Path p, String line) throws IOException {
        Files.write(p, List.of(line), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public static long countLines(Path p) throws IOException {
        try (Stream<String> lines = Files.lines(p)) {
            return lines.count();
        }
    }

    public static void copyBuffered(Path src, Path dst) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(src);
                BufferedWriter writer = Files.newBufferedWriter(dst)) {
            String line;
            
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
        }
    }

    public static List<Item> readCsv(Path p) throws IOException {
        try (Stream<String> lines = Files.lines(p)) {
            return lines.skip(1)
                    .filter(line -> !line.isBlank())
                    .map(line -> line.split(","))
                    .map(parts -> new Item(parts[0].trim(), Integer.parseInt(parts[1].trim())))
                    .toList();
        }
    }
}
