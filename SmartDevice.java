import java.time.LocalDateTime;
import java.util.UUID;

public class SmartDevice {
    private final String deviceId;
    private final LocalDateTime manufacturingDate;
    private final String serialNumber;
    private String deviceName;
    private boolean enabled;
    private int hashedEncryptionKey;
    private int hashedAdminPassword;
    private final LocalDateTime startupTime;

    public SmartDevice(String name) {
        this.deviceId = UUID.randomUUID().toString();
        this.manufacturingDate = LocalDateTime.now();
        this.serialNumber = UUID.randomUUID().toString().substring(0,8);
        this.deviceName = name;
        this.startupTime = LocalDateTime.now();
    }

    public String getDeviceId() { return deviceId; }
    public LocalDateTime getManufacturingDate() { return manufacturingDate; }
    public String getSerialNumber() { return serialNumber; }
    public long getUptime() { return java.time.Duration.between(startupTime, LocalDateTime.now()).toSeconds(); }

    public void setEncryptionKey(String key) { this.hashedEncryptionKey = key.hashCode(); }
    public void setAdminPassword(String pass) { this.hashedAdminPassword = pass.hashCode(); }
    public boolean validateEncryptionKey(String key) { return hashedEncryptionKey == key.hashCode(); }
    public boolean validateAdminPassword(String pass) { return hashedAdminPassword == pass.hashCode(); }

    public String getDeviceName() { return deviceName; }
    public void setDeviceName(String n) { this.deviceName = n; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean e) { this.enabled = e; }

    public static void main(String[] args) {
        SmartDevice dev = new SmartDevice("SensorX");
        System.out.println("Device ID: "+dev.getDeviceId());
        dev.setEncryptionKey("secretKey");
        System.out.println("Validate key: "+dev.validateEncryptionKey("secretKey"));
    }
}