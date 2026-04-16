


	public class yield1{
	    public static void main(String[] args) {

	        int num = 2;

	        String result = switch(num) {
	            case 1 -> "One";

	            case 2 -> {
	                System.out.println("Inside block");
	                yield "Two";   // value return karega
	            }

	            default -> "Other";
	        };

	        System.out.println(result);
	    }
	}