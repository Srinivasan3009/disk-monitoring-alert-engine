
public class Configuration {

    private final String targetDrivePath;
    
    private final long thresholdBytes;

    public Configuration(String targetDrivePath, long thresholdBytes) {
        if (targetDrivePath == null || targetDrivePath.trim().isEmpty()) {
            throw new IllegalArgumentException("Target drive path cannot be null or empty.");
        }
        if (thresholdBytes <= 0) {
            throw new IllegalArgumentException("Threshold must be a positive value.");
        }
        this.targetDrivePath = targetDrivePath;
        this.thresholdBytes = thresholdBytes;
    }

    public String getTargetDrivePath() {
        return targetDrivePath;
    }

    public long getThresholdBytes() {
        return thresholdBytes;
    }
}
