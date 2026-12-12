package homework3;

public class Manager extends Employee {

    public Manager() {
    salary = 3700.00;
    }

    @Override
    public void calculateBonus() {
        System.out.println("Bonus salary is: " + (salary + 440.20) );
    }
}
