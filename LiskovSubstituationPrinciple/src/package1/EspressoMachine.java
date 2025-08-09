package package1;

public class EspressoMachine extends CoffeeMachine{
    @Override
    public void prepare() {
        System.out.println("Making espresso...");
    }
}
