package Programms;
import java.util.ArrayList;
import java.util.List;

class DeviceInfo {
    int serialNo;
    String employeeId;
    String deviceType;
    String deviceSerialNumber;

    public DeviceInfo(int serialNo, String employeeId, String deviceType, String deviceSerialNumber) {
        this.serialNo = serialNo;
        this.employeeId = employeeId;
        this.deviceType = deviceType;
        this.deviceSerialNumber = deviceSerialNumber;
    }

    @Override
    public String toString() {
        return String.format("%-5d %-15s %-15s %-20s", serialNo, employeeId, deviceType, deviceSerialNumber);
    }
}

public class DeviceTable {
    public static void main(String[] args) {
        List<DeviceInfo> devices = new ArrayList<>();

        // Sample data
        devices.add(new DeviceInfo(1, "EMP001", "Laptop", "SN123456"));
        devices.add(new DeviceInfo(2, "EMP002", "Tablet", "SN789012"));
        devices.add(new DeviceInfo(3, "EMP003", "Mobile", "SN345678"));

        // Print header
        System.out.printf("%-5s %-15s %-15s %-20s%n", "S.no", "Employee ID", "Device Type", "Device Serial Number");
        System.out.println("---------------------------------------------------------------");

        // Print data
        for (DeviceInfo device : devices) {
            System.out.println(device);
        }
    }
}
