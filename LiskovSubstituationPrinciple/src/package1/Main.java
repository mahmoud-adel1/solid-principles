package package1;

public class Main {
    
    public static void main(String[] args) {
        CoffeeMachine[] coffeeMachines = {new BasicCoffeeMachine(), new EspressoMachine()};
        for (CoffeeMachine coffeeMachine : coffeeMachines) {
            coffeeMachine.prepare();
        }
    }
}
