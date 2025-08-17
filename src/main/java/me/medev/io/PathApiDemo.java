package me.medev.io;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.stream.Stream;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Demonstrates the usage of Path API and Files utility class
 */
public class PathApiDemo {
    private static final Logger LOGGER = Logger.getLogger(PathApiDemo.class.getName());
    private static final String EXAMPLE_DIR = "example";
    private static final String EXAMPLE_SUBDIR = "example/directory";

    private PathApiDemo() {
        // Private constructor to prevent instantiation
    }

    public static void demonstratePathOperations() throws IOException {
        // Creating and manipulating paths
        Path path1 = Paths.get(EXAMPLE_DIR, "directory", "file.txt");

        LOGGER.info("Path elements:");
        LOGGER.info(() -> "- File name: " + path1.getFileName());
        LOGGER.info(() -> "- Parent: " + path1.getParent());
        LOGGER.info(() -> "- Root: " + path1.getRoot());

        // Path normalization and resolution
        Path base = Paths.get("base/directory");
        Path relative = Paths.get("../other/file.txt");
        Path resolved = base.resolve(relative).normalize();
        LOGGER.info(() -> "Resolved path: " + resolved);

        // Creating directories
        Files.createDirectories(Paths.get(EXAMPLE_SUBDIR));

        // Creating and writing to a file
        Path filePath = Paths.get("example/directory/test.txt");
        Files.writeString(filePath, "Hello, Path API!");

        // Reading file content
        String content = Files.readString(filePath);
        LOGGER.info(() -> "File content: " + content);

        // File attributes
        BasicFileAttributes attrs = Files.readAttributes(
                filePath, BasicFileAttributes.class);
        LOGGER.info("File attributes:");
        LOGGER.info(() -> "- Creation time: " + attrs.creationTime());
        LOGGER.info(() -> "- Last modified: " + attrs.lastModifiedTime());
        LOGGER.info(() -> "- Size: " + attrs.size() + " bytes");

        // Directory streaming
        try (Stream<Path> stream = Files.list(Paths.get(EXAMPLE_SUBDIR))) {
            LOGGER.info("Directory contents:");
            stream.forEach(path -> LOGGER.info(() -> "- " + path.getFileName()));
        }

        // File walking
        try (Stream<Path> stream = Files.walk(Paths.get(EXAMPLE_DIR))) {
            LOGGER.info("Walking directory tree:");
            stream.forEach(path -> LOGGER.info(() -> "- " + path));
        }

        // File visiting
        Files.walkFileTree(Paths.get(EXAMPLE_DIR), new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult visitFile(Path file,
                    BasicFileAttributes attrs) {
                LOGGER.info(() -> "Visited file: " + file);
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult preVisitDirectory(Path dir,
                    BasicFileAttributes attrs) {
                LOGGER.info(() -> "About to visit directory: " + dir);
                return FileVisitResult.CONTINUE;
            }
        });

        // Watching directory for changes
        try (WatchService watcher = FileSystems.getDefault().newWatchService()) {
            Path dir = Paths.get(EXAMPLE_SUBDIR);
            dir.register(watcher,
                    StandardWatchEventKinds.ENTRY_CREATE,
                    StandardWatchEventKinds.ENTRY_DELETE,
                    StandardWatchEventKinds.ENTRY_MODIFY);

            LOGGER.info("Watching directory for changes...");
            WatchKey key = watcher.poll(); // Non-blocking check for events
            if (key != null) {
                for (WatchEvent<?> event : key.pollEvents()) {
                    LOGGER.info(() -> "Event kind: " + event.kind());
                    LOGGER.info(() -> "File affected: " + event.context());
                }
                key.reset();
            }
        }

        // Clean up
        try (Stream<Path> paths = Files.walk(Paths.get(EXAMPLE_DIR))) {
            paths.sorted(Path::compareTo)
                    .forEach(path -> {
                        try {
                            Files.delete(path);
                        } catch (IOException e) {
                            LOGGER.log(Level.WARNING, "Failed to delete: {0}", path);
                        }
                    });
        }
    }
}
