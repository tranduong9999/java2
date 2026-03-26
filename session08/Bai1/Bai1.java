import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class HardwareConnection {
    private static HardwareConnection instance;

    private HardwareConnection() {
        System.out.println("HardwareConnection: Da ket noi phan cung.");
    }

    public static HardwareConnection getInstance() {
        if (instance == null) {
            instance = new HardwareConnection();
        }
        return instance;
    }

    public void connect() {}
    public void disconnect() {
        System.out.println("HardwareConnection: Ngat ket noi.");
    }
}

interface Device {
    void turnOn();
    void turnOff();
}

class Light implements Device {
    @Override
    public void turnOn() { System.out.println("Den: Bat sang."); }
    @Override
    public void turnOff() { System.out.println("Den: Tat."); }
}

class Fan implements Device {
    @Override
    public void turnOn() { System.out.println("Quat: Quay."); }
    @Override
    public void turnOff() { System.out.println("Quat: Dung."); }
}

class AirConditioner implements Device {
    @Override
    public void turnOn() { System.out.println("Dieu hoa: Lam mat."); }
    @Override
    public void turnOff() { System.out.println("Dieu hoa: Ngung."); }
}

abstract class DeviceFactory {
    public abstract Device createDevice();
}

class LightFactory extends DeviceFactory {
    @Override
    public Device createDevice() {
        System.out.println("LightFactory: Da tao den moi.");
        return new Light();
    }
}

class FanFactory extends DeviceFactory {
    @Override
    public Device createDevice() {
        System.out.println("FanFactory: Da tao quat moi.");
        return new Fan();
    }
}

class AirConditionerFactory extends DeviceFactory {
    @Override
    public Device createDevice() {
        System.out.println("AirConditionerFactory: Da tao dieu hoa moi.");
        return new AirConditioner();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Device> devices = new ArrayList<>();
        HardwareConnection connection = null;

        while (true) {
            System.out.println("\n1. Ket noi phan cung | 2. Tao thiet bi | 3. Bat/Tat | 4. Thoat");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 4) break;

            switch (choice) {
                case 1 -> connection = HardwareConnection.getInstance();
                case 2 -> {
                    System.out.println("Chon loai: 1. Den | 2. Quat | 3. Dieu hoa");
                    int type = Integer.parseInt(sc.nextLine());
                    DeviceFactory factory = switch (type) {
                        case 1 -> new LightFactory();
                        case 2 -> new FanFactory();
                        case 3 -> new AirConditionerFactory();
                        default -> null;
                    };
                    if (factory != null) devices.add(factory.createDevice());
                }
                case 3 -> {
                    if (devices.isEmpty()) {
                        System.out.println("Chua co thiet bi nao.");
                        break;
                    }
                    for (int i = 0; i < devices.size(); i++) {
                        System.out.println(i + ". " + devices.get(i).getClass().getSimpleName());
                    }
                    int index = Integer.parseInt(sc.nextLine());
                    System.out.println("1. Bat | 2. Tat");
                    int op = Integer.parseInt(sc.nextLine());
                    if (op == 1) devices.get(index).turnOn();
                    else devices.get(index).turnOff();
                }
            }
        }
        sc.close();
    }
}