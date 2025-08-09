package package3;

public class Employee {
    protected int hoursWorked;
    double calculateSalary() {
        return hoursWorked * 10;
    }
}

class fullTime extends Employee {

    @Override
    double calculateSalary() {
        return hoursWorked + 2000;
    }
}

class partTime extends Employee {

    @Override
    double calculateSalary() {
        return hoursWorked + 8;
    }
}
