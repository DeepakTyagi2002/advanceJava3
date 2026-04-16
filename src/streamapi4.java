import java.util.*;
public class streamapi4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l1=List.of(10,34,56,76,47,47,56);
	//first way 	
			l1.stream().reduce((e1,e2)->e1*e2).ifPresent(System.out::println);
//or        
			
			Optional x=l1.stream().reduce((e1,e2)->e1*e2);
			System.out.println(x);
			
			

			//second ways
			//using identites value
			int sum=l1.stream().reduce(0,(e1,e2)->e1+e2);
			System.out.println(sum);
			
			List<Integer> l2=List.of(10,34,56,34,76);
	        l2.stream().reduce((e1,e2)->e1+e2).ifPresent(System.out::println);
	        l2.stream().reduce((e1,e2)->e1*e2).ifPresent(System.out::println);
	        l2.stream().reduce((e1, e2) -> e1 > e2 ? e1 : e2).ifPresent(System.out::println);
	        int total = l1.stream().reduce(0, (a, b) -> a+ 1);
	        System.out.println(total);
	        int sum1 = l1.stream()
	                .filter(e -> e % 2 == 0)
	                .reduce(0, (e1, e2) -> e1 + e2);

	    System.out.println(sum1);
	   
	   // l1.stream()
	   // .filter(s -> s.length() > 3)
	   // .forEach(System.out::println);
	    int result = l1.stream()
	               .filter(e -> e % 2 != 0)
	               .reduce(1, (e1, e2) -> e1 * e2);
                    System.out.println(result);
			
	}

}
