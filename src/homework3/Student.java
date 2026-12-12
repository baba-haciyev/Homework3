package homework3;

public class Student {
    public String name;
    public int age;
    public double grade;


    public void study(){
        System.out.println(name + " is studying");
    }

    public String introduce(){
     return this.name + this.age + this.grade;
    }

    public void displayGrade(){
        System.out.println("Grade-" + this.grade);


    }

    public static void giveMotivation(){
        System.out.println("Study hard for your dreams");
    }
}
