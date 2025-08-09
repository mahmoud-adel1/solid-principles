package package1;

public class Main {
    public static void main(String[] args) {
        Workable[] workables = {new Human(), new Robot()};
        Eatable[] eatables = {new Human()};
        for (Workable workable : workables) {
            workable.work();
        }

        for (Eatable eatable : eatables) {
            eatable.eat();
        }
    }
}
