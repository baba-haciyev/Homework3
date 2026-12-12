package homework3;

public abstract class Employee {
public String name;
public double salary;

public void displayInfo(){
    System.out.println(name+" "+salary);
}


public abstract void calculateBonus();
}
