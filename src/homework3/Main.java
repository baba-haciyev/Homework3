package homework3;

public class Main {
    public static void main(String[] args) {
//        BankAccount hesab1 = new BankAccount("Musa", 750.00 );
//        BankAccount hesab2 = new BankAccount("Suleyman", 900.00 );
//
//        hesab1.displayBalance();
//
//        hesab1.deposit( 200);
//
//        hesab1.displayBalance();
//
//        hesab2.withdraw(100);
//        hesab2.displayBalance();
//        Student student1  = new Student();
//        Student student2 = new Student();
//        Student student3 = new Student();
//
//        student1.name = "Musa";
//        student1.age = 18;
//        student1.grade = 65;
//
//        student2.name = "Suleyman";
//        student2.age = 19;
//        student2.grade = 68;
//
//        student3.name = "Xalid";
//        student3.age = 18;
//        student3.grade = 51;
//
//
//        student2.introduce();
//        System.out.println("Name: " + student1.name + " Age: " + student1.age + " Grade: " + student1.grade);
//
//
//        student3.displayGrade();
//
//        Student.giveMotivation();

//        Cat cat = new Cat();
//        Dog dog = new Dog();
//        Bird bird = new Bird();
//dog.name = "cesi";
//        dog.makeSound();
//
//
//        cat.sleep();


//        Teacher teacher = new Teacher();
//        Student2 student = new Student2();
//
//        teacher.setAge(45);
//         student.setStudentId("B-2343");
//         student.setName("Hesenqulu");
//student.introduce();
//
//
//        System.out.println("Adim-" + student.getName() + " id:" + student.getStudentId());



       Manager manager = new Manager();
       Developer developer = new Developer();
       Designer designer = new Designer();

manager.name = "Perviz";
developer.name = "Veli";
designer.name = "Elsen";





        manager.calculateBonus();
        developer.calculateBonus();
    designer.calculateBonus();

    manager.displayInfo();
    developer.displayInfo();
    designer.displayInfo();
    }

}
