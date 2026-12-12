package homework3;

public class Developer extends Employee {

    public Developer() {
        salary = 3000.40;
    }

    @Override
    public void calculateBonus() {
        System.out.println("Bonus salary is: " + (salary + 420.50) );
    }
}
