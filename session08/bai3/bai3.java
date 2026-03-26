import java.util.Scanner;
import java.util.Stack;

interface Command {
    void execute();
    void undo();
}

class Light {
    public void on() { System.out.println("Den: Bat"); }
    public void off() { System.out.println("Den: Tat"); }
}

class AirConditioner {
    private int temperature = 25;
    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println("Dieu hoa: Nhiet do = " + temperature);
    }
    public int getTemperature() { return temperature; }
}

class LightOnCommand implements Command {
    private Light light;
    public LightOnCommand(Light light) { this.light = light; }
    public void execute() { light.on(); }
    public void undo() { light.off(); }
}

class LightOffCommand implements Command {
    private Light light;
    public LightOffCommand(Light light) { this.light = light; }
    public void execute() { light.off(); }
    public void undo() { light.on(); }
}

class ACSetTemperatureCommand implements Command {
    private AirConditioner ac;
    private int prevTemperature;
    private int newTemperature;

    public ACSetTemperatureCommand(AirConditioner ac, int newTemp) {
        this.ac = ac;
        this.newTemperature = newTemp;
    }

    public void execute() {
        prevTemperature = ac.getTemperature();
        ac.setTemperature(newTemperature);
    }

    public void undo() {
        System.out.print("Undo: ");
        ac.setTemperature(prevTemperature);
    }
}

class RemoteControl {
    private Command[] buttons;
    private Stack<Command> undoHistory;

    public RemoteControl(int numberOfButtons) {
        buttons = new Command[numberOfButtons];
        undoHistory = new Stack<>();
    }

    public void setCommand(int slot, Command command) {
        buttons[slot] = command;
    }

    public void pressButton(int slot) {
        if (buttons[slot] != null) {
            buttons[slot].execute();
            undoHistory.push(buttons[slot]);
        } else {
            System.out.println("Nut chua duoc gan lenh.");
        }
    }

    public void pressUndo() {
        if (!undoHistory.isEmpty()) {
            Command lastCommand = undoHistory.pop();
            lastCommand.undo();
        } else {
            System.out.println("Khong co lenh nao de Undo.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RemoteControl remote = new RemoteControl(5);
        Light livingRoomLight = new Light();
        AirConditioner ac = new AirConditioner();

        while (true) {
            System.out.println("\n1. Gan lenh | 2. Bam nut | 3. Undo | 4. Thoat");
            int choice = Integer.parseInt(sc.nextLine());
            if (choice == 4) break;

            switch (choice) {
                case 1 -> {
                    System.out.println("Chon nut (0-4):");
                    int slot = Integer.parseInt(sc.nextLine());
                    System.out.println("Loai: 1. Bat den | 2. Tat den | 3. Set AC 26°C");
                    int type = Integer.parseInt(sc.nextLine());
                    Command cmd = switch (type) {
                        case 1 -> {
                            System.out.println("Da gan LightOnCommand cho nut " + slot);
                            yield new LightOnCommand(livingRoomLight);
                        }
                        case 2 -> {
                            System.out.println("Da gan LightOffCommand cho nut " + slot);
                            yield new LightOffCommand(livingRoomLight);
                        }
                        case 3 -> {
                            System.out.println("Da gan ACSetTempCommand(26) cho nut " + slot);
                            yield new ACSetTemperatureCommand(ac, 26);
                        }
                        default -> null;
                    };
                    remote.setCommand(slot, cmd);
                }
                case 2 -> {
                    System.out.println("Bam nut so:");
                    int slot = Integer.parseInt(sc.nextLine());
                    remote.pressButton(slot);
                }
                case 3 -> {
                    System.out.println("Nhan Undo");
                    remote.pressUndo();
                }
            }
        }
        sc.close();
    }
}