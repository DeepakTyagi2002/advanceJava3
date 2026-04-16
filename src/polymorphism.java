
//public class polymorphism {

	class MathOp {

	    int add(int a, int b) {
	        return a + b;
	    }

	    int add(int a, int b, int c) {  // same name, different parameters
	        return a + b + c;
	    }
	}

	public class  polymorphism {
	    public static void main(String[] args) {

	        MathOp m = new MathOp();

	        System.out.println(m.add(2, 3));
	        System.out.println(m.add(2, 3, 4));
	    }
	}
