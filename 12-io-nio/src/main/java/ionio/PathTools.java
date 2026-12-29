package ionio;

import java.nio.file.Path;

public class PathTools {

    public static String extension(Path p) {
        Path fileName = p.getFileName();
        
        if (fileName == null) {
            return "";
        }

        String name = fileName.toString();
        int dot = name.lastIndexOf('.');

        return dot > 0 ? name.substring(dot + 1) : "";
    }

    public static Path safeResolve(Path base, String child) {
        Path root = base.toAbsolutePath().normalize();
        Path resolved = root.resolve(child).normalize();

        if (!resolved.startsWith(root)) {
            throw new IllegalArgumentException("Klasör dışına çıkılamaz: " + child);
        }

        return resolved;
    }
}
