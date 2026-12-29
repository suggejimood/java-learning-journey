package ionio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Demo {

    public static void main(String[] args) throws Exception {
        Path dir = Files.createTempDirectory("io-nio");

        try {
            run(dir);
        } finally {
            deleteTree(dir);
        }
    }

    private static void run(Path dir) throws Exception {
        System.out.println("--- PathTools ---");
        System.out.println("extension: " + PathTools.extension(Path.of("rapor.pdf")));
        System.out.println("safeResolve: " + dir.relativize(PathTools.safeResolve(dir, "a/../b.txt")));
        
        try {
            PathTools.safeResolve(dir, "../gizli.txt");
        } catch (IllegalArgumentException e) {
            System.out.println("safeResolve(\"../gizli.txt\"): " + e.getMessage());
        }

        System.out.println("--- TextFiles ---");
        Path csv = dir.resolve("urunler.csv");
        TextFiles.writeLines(csv, List.of("ad,adet", "Kalem,10"));
        TextFiles.append(csv, "Defter,5");
        System.out.println("countLines: " + TextFiles.countLines(csv));
        System.out.println("readCsv: " + TextFiles.readCsv(csv));

        Path sub = Files.createDirectories(dir.resolve("yedek"));
        TextFiles.copyBuffered(csv, sub.resolve("urunler.csv"));

        System.out.println("--- Trees ---");
        System.out.println("findByExtension: " + Trees.findByExtension(dir, "csv").size() + " dosya");
        System.out.println("totalSize: " + Trees.totalSize(dir) + " byte");

        System.out.println("--- Serialization ---");
        Session copy = Serialization.deserialize(Serialization.serialize(new Session("mehmet", "gizli")));
        System.out.println("user: " + copy.getUser() + ", token: " + copy.getToken());
    }

    private static void deleteTree(Path dir) throws IOException {
        try (Stream<Path> paths = Files.walk(dir)) {
            for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) {
                Files.delete(path);
            }
        }
    }
}
