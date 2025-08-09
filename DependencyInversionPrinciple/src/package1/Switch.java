package package1;

public class Switch {

    private SwitchableDevice switchableDevice;

    public Switch(SwitchableDevice switchableDevice) {
        this.switchableDevice = switchableDevice;
    }

    public void operate() {
        switchableDevice.turnOn();
    }
}
