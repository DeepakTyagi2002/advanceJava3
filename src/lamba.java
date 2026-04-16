
//public class lamba11 {

	interface MyInterface {
	    void show();
	}

	public class lamba {
	    public static void main(String[] args) {

	        MyInterface obj = () -> {
	            System.out.println("Hello Lambda");
	        };

	        obj.show();
	    }
	}