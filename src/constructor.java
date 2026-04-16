class Studenrt {
    String name;
    int age;

    // Constructor
    Studenrt(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class constructor {
    public static void main(String[] args) {

        // Creating objects using constructor
        Studenrt s1 = new Studenrt("Rahul", 20);
        Studenrt s2 = new Studenrt("Neha", 21);

        s1.display();
        s2.display();
    }
}
