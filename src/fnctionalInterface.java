
//public class fnctionalInterface {

	@FunctionalInterface
	interface Add {
	    int sum(int a, int b);
	}

	public class fnctionalInterface  {
	    public static void main(String[] args) {

	        Add obj = (a, b) -> a + b;

	        System.out.println("Sum: " + obj.sum(5, 3));
	    }
	}