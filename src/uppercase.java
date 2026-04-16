
import java.util.*;

public class uppercase{
    public static void main(String[] args) {

        List<String> names = Arrays.asList("ashish", "rahul", "neha", "amit");   
        
  
        names.forEach(name -> System.out.println(name.toUpperCase()));

    }
}
