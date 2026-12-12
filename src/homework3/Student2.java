package homework3;

public class Student2 extends Person{
    private String studentId;

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    public void study(){
        System.out.println("Student is studying");
    }


}
