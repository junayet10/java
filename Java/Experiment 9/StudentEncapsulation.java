class Student {
    private String name;
    private String id;
    private double cgpa;

    public void setValues(String name, String id, double cgpa) {
        this.name = name;
        this.id = id;
        this.cgpa = cgpa;
    }

    public void showInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("CGPA: " + cgpa);
    }
}

public class StudentEncapsulation {
    public static void main(String[] args) {

        Student s = new Student();

        s.setValues("Junayet", "CSE101", 3.85);
        s.showInfo();
    }
}