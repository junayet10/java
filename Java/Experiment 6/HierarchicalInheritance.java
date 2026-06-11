class Person {
    void displayInfo() {
        System.out.println("This is a person");
    }
}

class Doctor extends Person {
    void work() {
        System.out.println("Doctor treats patients");
    }
}

class Teacher extends Person {
    void work() {
        System.out.println("Teacher teaches students");
    }
}

class Engineer extends Person {
    void work() {
        System.out.println("Engineer develops systems");
    }
}

public class HierarchicalInheritance {
    public static void main(String[] args) {

        Doctor d = new Doctor();
        d.displayInfo();
        d.work();

        Teacher t = new Teacher();
        t.displayInfo();
        t.work();

        Engineer e = new Engineer();
        e.displayInfo();
        e.work();
    }
}