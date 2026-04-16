

	// Sealed class
	sealed class Shape permits Circle, Rectangle { }

	// Record class
	record Circle(double radius) implements Shape { }

	record Rectangle(double length, double width) implements Shape { }

	public class rescordsss {

	    public static void main(String[] args) {

	        Shape s = new Circle(5);

	        // Switch Expression with yield
	        String result = switch (s) {

	            case Circle c -> {
	                double area = 3.14 * c.radius() * c.radius();
	                yield "Circle Area: " + area;
	            }

	            case Rectangle r -> {
	                double area = r.length() * r.width();
	                yield "Rectangle Area: " + area;
	            }
	        };

	        System.out.println(result);
	    }
	}