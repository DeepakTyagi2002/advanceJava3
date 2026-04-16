
public class methodreference 
import java.util.*;
import java.util.function.*;

// Functional Interface
@FunctionalInterface
interface MyInterface {
    void sayHello(String name);
}

class methodreference {

    // Static Method
    public static void staticMethod(String msg) {
        System.out.println("Static Method: " + msg);
    }

    // Instance Method
    public void instanceMethod(String msg) {
        System.out.println("Instance Method: " + msg);
    }

    // Constructor
    methodreference() {
        System.out.println("Constructor Called");
    }

    public static void main(String[] args) {

        // 1. Lambda Expression
        MyInterface obj1 = (name) -> {
            System.out.println("Hello " + name);
        };
        obj1.sayHello("Deepak");

        // 2. Method Reference (Static)
        MyInterface obj2 = Demo::staticMethod;
        obj2.sayHello("Using Static Method Ref");

        // 3. Method Reference (Instance Method)
        methodreference d = new methodreference();
        MyInterface obj3 = d::instanceMethod;
        obj3.sayHello("Using Instance Method Ref");

        // 4. Method Reference (Arbitrary Object)
        List<String> list = Arrays.asList("java", "python", "c++");
        list.forEach(String::toUpperCase); // just calling method

        // printing properly
        list.forEach(System.out::println);

        // 5. Constructor Reference
        Supplier<Demo> obj4 = Demo::new;
        obj4.get();
    }
}
