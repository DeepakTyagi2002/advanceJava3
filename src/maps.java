import java.util.*;
public class maps {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<String,Integer> map=new HashMap<>();
		map.put("Aplle",33);
		map.put("Atplle",35);
		map.put("Aprtlle",38);
		map.put("Apklle",87);
		System.out.println(map);
		map.remove("Aplle");
		System.out.println(map);
		
		if(map.containsValue(35)) {
			System.out.println("value is presnt");
		}
		else {
			System.out.println("value not  is presnt");
		}
		
		Stack<Integer> num=new Stack<>();
		num.push(10);
		num.push(104);
		num.push(103);
		num.push(130);
		System.out.println(num);
		System.out.println(num.search(130));
		System.out.println(num.peek());
		System.out.println(num);
		System.out.println(num.pop());
		System.out.println(num);
     
		Queue<Integer> queue=new LinkedList<>();
		queue.offer(103);
		queue.offer(38);
		queue.add(10);
		queue.offer(107);
		queue.offer(108);
		System.out.println(queue);
		System.out.println(queue.contains(30));
		System.out.println(queue.contains(10));
		System.out.println(queue.poll());
		System.out.println(queue);
        

		
	}

}
