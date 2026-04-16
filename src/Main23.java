
public class Main23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=3;
		int b=5;
		 char ch = '+'; 
            switch(ch) {
           
            case '+':
               System.out.println("Addition = " + (a + b));
                break;

            case '-':
                System.out.println("Subtraction = " + (a - b));
                break;

            case '*':
                System.out.println("Multiplication = " + (a * b));
                break;

            case '/':
                System.out.println("Division = " + (a / b));
                break;

            default:
                System.out.println("Wrong operator");
        }
            switch (ch) {
            case '+' -> System.out.println("Addition = " + (a + b));
            case '-' -> System.out.println("Subtraction = " + (a - b));
            case '*' -> System.out.println("Multiplication = " + (a * b));
            case '/' -> System.out.println("Division = " + (a / b));
            default -> System.out.println("Wrong operator");
        }
               int result=switch(ch) {
               case '+'->a+b;
               case '-'->a-b;
               case '*'->a*b;
               case '/'->a/b;
               default -> -1;
               
               };
               System.out.println(result);
              
               String day="monday";
               int d=switch(day) {
               case "monday","friday","sunday"->6;
               case "tuesday"->7;
               case "wednesday"->9;
               case "thursday","saturday"->9;
               default->-1;
               };
               System.out.println(d);
                 }
}
	
			
	String month = "january";
    
    String season = switch (month) {
        case "november", "december", "january", "february" -> {
            System.out.println("greetings of the day");
            yield "winter";
        }
        case "june", "july" -> {
            System.out.println("greetings of the day");
            yield "summer";
        }
        default -> {
            yield "invalid month";
        
    
    
    System.out.println("Season: " + season);
    int number=2;
    String output=switch(number){
          case 1:{
                 yield "one";
    }
    case 2 :{
          yield "two";
    }
    default :{
    yield "invalid";
   }
};
System.out.println(output);

	
    
	
	}

}
