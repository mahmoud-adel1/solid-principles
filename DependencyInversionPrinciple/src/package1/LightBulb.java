package package1;

public class LightBulb implements SwitchableDevice{

    @Override
    public void turnOn() {
        System.out.println("Light Bulb is turned on");
    }

    @Override
    public void turnOff() {
        System.out.println("Light Bulb is turned off");
    }
}
