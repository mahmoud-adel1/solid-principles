package package1;

public class Main {
    public static void main(String[] args) {
        SwitchableDevice lightBulb = new LightBulb();
        Switch lightSwitch = new Switch(lightBulb);
        lightSwitch.operate();
    }
}
