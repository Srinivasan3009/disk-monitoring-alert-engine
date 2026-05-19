import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.concurrent.atomic.AtomicLong;

public class DriveSizeFinder {

    public static long calculateTotalSize(String rootPath) throws IOException {
    AtomicLong totalSize = new AtomicLong(0);

    try {

        Files.walkFileTree(Paths.get(rootPath),
                new SimpleFileVisitor<Path>() {

                    @Override
                    public FileVisitResult visitFile(Path file,
                                                     BasicFileAttributes attrs) {

                        totalSize.addAndGet(attrs.size());
                        return FileVisitResult.CONTINUE;
                    }

                    @Override
                    public FileVisitResult visitFileFailed(Path file,
                                                           IOException exc) {

                        System.out.println("Skipped: " + file);
                        return FileVisitResult.CONTINUE;
                    }
                });

    } catch (IOException e) {
        e.printStackTrace();
    }

    return totalSize.get();
    }
}
