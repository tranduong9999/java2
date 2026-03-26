import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface Observer {
    void update(int temperature);
}

interface Subject {
    void attach(Observer o);
    void detach(Observer o);
    void notifyObservers();
}

interface Command {
    void execute();
}

class Light {
    public void off() { System.out.println("Den: Tat"); }
}

class Fan implements Observer {
    private String speed = "Tat";
    
    public void setSpeed(String speed) {
        this.speed = speed;
        System.out.println("Quat: Chay toc do " + speed);
    }

    @Override
    public void update(int temperature) {
        if (temperature > 30) {
            setSpeed("manh");
            System.out.println("Quat: Nhiet do cao, tu dong chay toc do manh");
        } else if (temperature < 20) {
            setSpeed("thap");
        }
    }
}

class AirConditioner implements Observer {
    private int temperature = 25;

    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println("Dieu hoa: Nhiet do = " + temperature);
    }

    @Override
    public void update(int temperature) {
        if (temperature > 30) {
            System.out.println("Dieu hoa: Dang duy tri lam mat tai " + this.temperature + "°C");
        }
    }
}

class TemperatureSensor implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private int temperature;

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        System.out.println("Cam bien: Nhiet do = " + temperature);
        notifyObservers();
    }

    @Override
    public void attach(Observer o) { observers.add(o); }
    @Override
    public void detach(Observer o) { observers.remove(o); }
    @Override
    public void notifyObservers() {
        for (Observer o : observers) o.update(temperature);
    }
}

class SleepModeCommand implements Command {
    private Light light;
    private AirConditioner ac;
    private Fan fan;

    public SleepModeCommand(Light light, AirConditioner ac, Fan fan) {
        this.light = light;
        this.ac = ac;
        this.fan = fan;
    }

    @Override
    public void execute() {
        System.out.println("SleepMode: Tat den");
        light.off();
        System.out.println("SleepMode: Dieu hoa set 28°C");
        ac.setTemperature(28);
        System.out.println("SleepMode: Quat toc do thap");
        fan.setSpeed("thap");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        Light light = new Light();
        AirConditioner ac = new AirConditioner();
        Fan fan = new Fan();
        TemperatureSensor sensor = new TemperatureSensor();
        
        sensor.attach(ac);
        sensor.attach(fan);
        
        Command sleepMode = new SleepModeCommand(light, ac, fan);

        while (true) {
            System.out.println("\n1. Kich hoat che do ngu | 2. Thay doi nhiet do | 3. Thoat");
            int choice = Integer.parseInt(sc.nextLine());
            
            if (choice == 3) break;
            
            switch (choice) {
                case 1 -> sleepMode.execute();
                case 2 -> {
                    System.out.print("Nhap nhiet do gia lap: ");
                    int temp = Integer.parseInt(sc.nextLine());
                    sensor.setTemperature(temp);
                }
            }
        }
        sc.close();
    }
}

**