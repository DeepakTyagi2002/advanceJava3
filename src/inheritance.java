

class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Doge extends Animal {   // inheritance
    void bark() {
        System.out.println("Dog is barking");
    }
}

public class inheritance  {
    public static void main(String[] args) {

        Doge d = new Doge();

        d.eat();   // from parent class
        d.bark();  // from child class
    }
}