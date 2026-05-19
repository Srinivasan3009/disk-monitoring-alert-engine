import java.nio.file.*;

import static java.nio.file.StandardWatchEventKinds.ENTRY_CREATE;

public class DownloadWatcher {

    public static void main(String[] args) {

        Thread watcherThread = new Thread(() -> {
            try {

                WatchService watchService = FileSystems.getDefault().newWatchService();

                Path downloadPath = Paths.get("D:\\");

                downloadPath.register(watchService, ENTRY_CREATE);

                System.out.println("📡 Watching Downloads folder...");

                while (true) {

                    WatchKey key = watchService.take();

                    boolean fileDetected = false;

                    for (WatchEvent<?> event : key.pollEvents()) {

                        System.out.println("📥 Download detected: " + event.context());
                        fileDetected = true;
                    }

                    key.reset();

                    if (fileDetected) {

                        System.out.println("⚙ Triggering DriveMonitorApp...");

                        DriveMonitorApp.main(null);
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        watcherThread.setDaemon(true);
        watcherThread.start();

        System.out.println("Automation started...");
        while (true) {
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}