package homework3;

public class Designer extends Employee {
    public Designer() {
       salary = 2500.20;
    }

    @Override
    public void calculateBonus() {
        System.out.println("Bonus salary is: " + (salary + 240.00) );
    }
}
