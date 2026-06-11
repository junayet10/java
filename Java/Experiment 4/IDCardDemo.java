class IDCard {
    String name;
    String id;
    String department;

    IDCard(String name, String id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Department: " + department);
    }
}

public class IDCardDemo {
    public static void main(String[] args) {
        IDCard card = new IDCard("Junayet", "CSE101", "CSE");
        card.display();
    }
}