class Student {
    String name;

    static String college = "ITS";      // static variable (shared)
    final int rollNo;                   // final variable (cannot change)

    // constructor
    Student(String n, int r) {
        name = n;
        rollNo = r;
    }

    static void changeCollege() {
        college = "AKG";   // static method can change static variable
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("College: " + college);
        System.out.println();
    }
}

public class finalandstatic {
    public static void main(String[] args) {

        Student s1 = new Student("Rahul", 101);
        Student s2 = new Student("Amit", 102);

        s1.display();
        s2.display();

        Student.changeCollege();   // change static value

        System.out.println("After changing college:\n");

        s1.display();
        s2.display();
    }
}