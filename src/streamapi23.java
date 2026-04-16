import java.util.Comparator;
import java.util.List;

public class streamapi23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l1= List.of(23,44,45,56,78,99);
        //List <Integer> l2= l1.stream().sorted(Comparator.reverseOrder()).toList();
        List <Integer> l2=l1.stream().sorted((x,y)->y.compareTo(x)).toList();
        System.out.println(l2);
        int minimum=l1.stream().min((x,y)->x.compareTo(y)).get();
        System.out.println(l2);
        System.out.println(minimum);

        int maximum=l1.stream().max((x,y)->x.compareTo(y)).get();
        System.out.println(maximum);
		   

	}

}
