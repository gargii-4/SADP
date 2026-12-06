
class CeilingFan {
    String speed = "OFF";

    void high() {
        speed = "HIGH";
        System.out.println("Fan is running at HIGH speed");
    }

    void medium() {
        speed = "MEDIUM";
        System.out.println("Fan is running at MEDIUM speed");
    }

    void off() {
        speed = "OFF";
        System.out.println("Fan is OFF");
    }
}

class FanCommand {
    CeilingFan fan;
    String previousSpeed;

    FanCommand(CeilingFan fan) {
        this.fan = fan;
    }

    void execute(String newSpeed) {
        previousSpeed = fan.speed;

        if (newSpeed.equals("HIGH"))
            fan.high();
        else if (newSpeed.equals("MEDIUM"))
            fan.medium();
        else
            fan.off();
    }

    void undo() {
        System.out.println("Undo operation:");
        
        if (previousSpeed.equals("HIGH"))
            fan.high();
        else if (previousSpeed.equals("MEDIUM"))
            fan.medium();
        else
            fan.off();
    }
}

public class Main {
    public static void main(String[] args) {
        CeilingFan fan = new CeilingFan();

        FanCommand command = new FanCommand(fan);

        command.execute("HIGH");
        command.execute("MEDIUM");

        command.undo();
    }
}
