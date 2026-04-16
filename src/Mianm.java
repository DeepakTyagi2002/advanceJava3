abstract class Animal {
    abstract void sound();  
    
    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}
class Cat extends Animal{
	void sound()
{
		System.out.println("Hello cat class");}
}

public class Mianm {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
        d.sleep();
      Cat c = new Cat();
      //c.sleep();
        c.sound();
    }
}
