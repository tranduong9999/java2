import java.util.Scanner;

interface TemperatureSensor {
    double getTemperatureCelsius();
}

class OldThermometer {
    public int getTemperatureFahrenheit() {
        return 78; 
    }
}

class ThermometerAdapter implements TemperatureSensor {
    private OldThermometer oldThermometer;

    public ThermometerAdapter(OldThermometer oldThermometer) {
        this.oldThermometer = oldThermometer;
    }

    @Override
    public double getTemperatureCelsius() {
        int fahrenheit = oldThermometer.getTemperatureFahrenheit();
        return (fahrenheit - 32) * 5.0 / 9.0;
    }
}

class Light {
    public void turnOff() { System.out.println("FACADE: Tat den"); }
}

class Fan {
    public void turnOff() { System.out.println("FACADE: Tat quat"); }
    public void setLowSpeed() { System.out.println("FACADE: Quat chay toc do thap"); }
}

class AirConditioner {
    public void turnOff() { System.out.println("FACADE: Tat dieu hoa"); }
    public void setTemperature(int temp) { System.out.println("FACADE: Dieu hoa set " + temp + "°C"); }
}

class SmartHomeFacade {
    private Light light;
    private Fan fan;
    private AirConditioner ac;
    private TemperatureSensor sensor;

    public SmartHomeFacade(TemperatureSensor sensor) {
        this.light = new Light();
        this.fan = new Fan();
        this.ac = new AirConditioner();
        this.sensor = sensor;
    }

    public void leaveHome() {
        light.turnOff();
        fan.turnOff();
        ac.turnOff();
    }

    public void sleepMode() {
        light.turnOff();
        ac.setTemperature(28);
        fan.setLowSpeed();
    }

    public void getCurrentTemperature() {
        double celsius = sensor.getTemperatureCelsius();
        int fahrenheit = ((OldThermometer)((ThermometerAdapter)sensor).getOldThermometer()).getTemperatureFahrenheit();
        System.out.printf("Nhiet do hien tai: %.1f°C (chuyen doi tu %d°F)\n", celsius, fahrenheit);
    }
    
    public TemperatureSensor getSensor() { return sensor; }
}

class ThermometerAdapterExtended extends ThermometerAdapter {
    private OldThermometer old;
    public ThermometerAdapterExtended(OldThermometer old) { 
        super(old); 
        this.old = old;
    }
    public OldThermometer getOldThermometer() { return old; }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OldThermometer oldSensor = new OldThermometer();
        TemperatureSensor adapter = new ThermometerAdapterExtended(oldSensor);
        SmartHomeFacade facade = new SmartHomeFacade(adapter);

        while (true) {
            System.out.println("\n1. Xem nhiet do | 2. Che do roi nha | 3. Che do ngu | 4. Thoat");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 4) break;

            switch (choice) {
                case 1 -> facade.getCurrentTemperature();
                case 2 -> facade.leaveHome();
                case 3 -> facade.sleepMode();
            }
        }
        sc.close();
    }
}