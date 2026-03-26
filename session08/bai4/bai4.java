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

class TemperatureSensor implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private int temperature;

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        System.out.println("Cam bien: Nhiet do = " + temperature);
        notifyObservers();
    }

    @Override
    public void attach(Observer o) {
        observers.add(o);
    }

    @Override
    public void detach(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(temperature);
        }
    }
}

class Fan implements Observer {
    @Override
    public void update(int temperature) {
        if (temperature < 20) {
            System.out.println("Quat: Nhiet do thap, tu dong TAT");
        } else if (temperature <= 25) {
            System.out.println("Quat: Nhiet do on dinh, chay toc do trung binh");
        } else {
            System.out.println("Quat: Nhiet do cao, chay toc do manh");
        }
    }
}

class Humidifier implements Observer {
    @Override
    public void update(int temperature) {
        System.out.println("May tao am: Dieu chinh do am cho nhiet do " + temperature);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TemperatureSensor sensor = new TemperatureSensor();
        Fan fan = new Fan();
        Humidifier humidifier = new Humidifier();

        while (true) {
            System.out.println("\n1. Dang ky thiet bi | 2. Set nhiet do | 3. Huy dang ky | 4. Thoat");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 4) break;

            switch (choice) {
                case 1 -> {
                    System.out.println("Chon: 1. Quat | 2. May tao am");
                    int type = Integer.parseInt(sc.nextLine());
                    if (type == 1) {
                        sensor.attach(fan);
                        System.out.println("Quat: Da dang ky nhan thong bao");
                    } else if (type == 2) {
                        sensor.attach(humidifier);
                        System.out.println("May tao am: Da dang ky");
                    }
                }
                case 2 -> {
                    System.out.print("Nhap nhiet do moi: ");
                    int temp = Integer.parseInt(sc.nextLine());
                    sensor.setTemperature(temp);
                }
                case 3 -> {
                    System.out.println("Huy dang ky: 1. Quat | 2. May tao am");
                    int type = Integer.parseInt(sc.nextLine());
                    if (type == 1) sensor.detach(fan);
                    else if (type == 2) sensor.detach(humidifier);
                    System.out.println("Da huy dang ky.");
                }
            }
        }
        sc.close();
    }
}