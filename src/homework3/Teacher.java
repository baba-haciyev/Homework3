package homework3;

public class Teacher extends Person {
    private String subject;


    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void teach(){
        System.out.println("Teacher is introducing new subject");
    }
}
