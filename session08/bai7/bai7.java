import java.util.*;

class HardwareConnection {
    private static HardwareConnection instance;

    private HardwareConnection() {
        System.out.println("[Singleton] Đã thiết lập kết nối phần cứng duy nhất.");
    }

    public static HardwareConnection getInstance() {
        if (instance == null) {
            instance = new HardwareConnection();
        }
        return instance;
    }
}

interface Observer {
    void update(double temperature);
}

abstract class Subject {
    private List<Observer> observers = new ArrayList<>();
    public void attach(Observer o) { observers.add(o); }
    public void detach(Observer o) { observers.remove(o); }
    public void notifyObservers(double temp) {
        for (Observer o : observers) o.update(temp);
    }
}

interface Device {
    void turnOn();
    void turnOff();
    String getName();
}

class Light implements Device {
    public void turnOn() { System.out.println("Đèn: Bật sáng."); }
    public void turnOff() { System.out.println("Đèn: Tắt."); }
    public String getName() { return "Đèn"; }
}

class Fan implements Device, Observer {
    private String status = "Tắt";
    public void turnOn() { status = "Bật"; System.out.println("Quạt: Đang quay."); }
    public void turnOff() { status = "Tắt"; System.out.println("Quạt: Dừng."); }
    public String getName() { return "Quạt"; }

    @Override
    public void update(double temp) {
        if (temp > 30) System.out.println("Quạt: Nhiệt độ cao (" + temp + "°C) -> Tự động chạy MẠNH.");
        else if (temp > 25) System.out.println("Quạt: Nhiệt độ ấm -> Chạy TRUNG BÌNH.");
    }
}

class AirConditioner extends Subject implements Device {
    private double currentTemp = 25;
    public void turnOn() { System.out.println("Điều hòa: Bật làm mát."); }
    public void turnOff() { System.out.println("Điều hòa: Ngắt."); }
    public String getName() { return "Điều hòa"; }

    public void setTemperature(double temp) {
        this.currentTemp = temp;
        System.out.println("Điều hòa: Đã set nhiệt độ = " + temp + "°C");
        notifyObservers(temp);
    }
}

abstract class DeviceFactory {
    public abstract Device createDevice();
}

class LightFactory extends DeviceFactory { public Device createDevice() { return new Light(); } }
class FanFactory extends DeviceFactory { public Device createDevice() { return new Fan(); } }
class ACFactory extends DeviceFactory { public Device createDevice() { return new AirConditioner(); } }

interface TemperatureSensor {
    double getTemperatureCelsius();
}

class OldThermometer {
    public int getTemperatureFahrenheit() { return 86; } 
}

class ThermometerAdapter implements TemperatureSensor {
    private OldThermometer old;
    public ThermometerAdapter(OldThermometer old) { this.old = old; }
    @Override
    public double getTemperatureCelsius() {
        return (old.getTemperatureFahrenheit() - 32) * 5.0 / 9.0;
    }
}

interface Command {
    void execute();
    void undo();
}

class TurnOnCommand implements Command {
    private Device device;
    public TurnOnCommand(Device d) { this.device = d; }
    public void execute() { device.turnOn(); }
    public void undo() { device.turnOff(); }
}

class TurnOffCommand implements Command {
    private Device device;
    public TurnOffCommand(Device d) { this.device = d; }
    public void execute() { device.turnOff(); }
    public void undo() { device.turnOn(); }
}

class SmartHomeFacade {
    private Light light;
    private Fan fan;
    private AirConditioner ac;
    private TemperatureSensor sensor;

    public SmartHomeFacade(Light l, Fan f, AirConditioner ac, TemperatureSensor s) {
        this.light = l; this.fan = f; this.ac = ac; this.sensor = s;
    }

    public void sleepMode() {
        System.out.println("\n[Facade] Kích hoạt chế độ Ngủ...");
        light.turnOff();
        ac.setTemperature(28);
        System.out.println("Quạt: Chế độ ban đêm cực êm.");
    }

    public void leaveHomeMode() {
        System.out.println("\n[Facade] Kích hoạt chế độ Rời nhà...");
        light.turnOff();
        fan.turnOff();
        ac.turnOff();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HardwareConnection.getInstance();

        AirConditioner ac = (AirConditioner) new ACFactory().createDevice();
        Light light = (Light) new LightFactory().createDevice();
        Fan fan = (Fan) new FanFactory().createDevice();
        ac.attach(fan);

        TemperatureSensor sensor = new ThermometerAdapter(new OldThermometer());
        SmartHomeFacade facade = new SmartHomeFacade(light, fan, ac, sensor);
        
        List<Device> deviceList = new ArrayList<>(Arrays.asList(light, fan, ac));
        Stack<Command> history = new Stack<>();

        while (true) {
            System.out.println("\n=== SMART HOME CONTROL ===");
            System.out.println("1. Bật/tắt thiết bị | 2. Chỉnh AC | 3. Xem nhiệt độ | 4. Ngủ | 5. Rời nhà | 6. Thêm thiết bị | 0. Thoát");
            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 0) break;

            switch (choice) {
                case 1 -> {
                    for (int i = 0; i < deviceList.size(); i++) 
                        System.out.println(i + ". " + deviceList.get(i).getName());
                    int idx = Integer.parseInt(sc.nextLine());
                    System.out.print("1. Bật | 2. Tắt: ");
                    int op = Integer.parseInt(sc.nextLine());
                    
                    Command cmd = (op == 1) ? new TurnOnCommand(deviceList.get(idx)) : new TurnOffCommand(deviceList.get(idx));
                    cmd.execute();
                    history.push(cmd);
                }
                case 2 -> {
                    System.out.print("Nhập nhiệt độ mới: ");
                    ac.setTemperature(Double.parseDouble(sc.nextLine()));
                }
                case 3 -> System.out.println("Nhiệt độ hiện tại: " + sensor.getTemperatureCelsius() + "°C");
                case 4 -> facade.sleepMode();
                case 5 -> facade.leaveHomeMode();
                case 6 -> {
                    System.out.println("Hệ thống hỗ trợ Factory Method, có thể thêm class Máy lọc không khí mà không sửa code cũ.");
                }
            }
        }
        sc.close();
    }
}