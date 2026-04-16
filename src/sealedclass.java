

	// Sealed class
	sealed class Shape permits Circle, Rectangle {
	    public void draw() {
	        System.out.println("Drawing shape");
	    }
	}

	// Allowed subclass (final)
	final class Circle extends Shape {
	    public void show() {
	        System.out.println("Circle class");
	    }
	}

	// Allowed subclass (non-sealed)
	non-sealed class Rectangle extends Shape {
	    public void show() {
	        System.out.println("Rectangle class");
	    }
	}

	// Main class
	public class sealedclass {
	    public static void main(String[] args) {

	        Circle c = new Circle();
	        c.draw();
	        c.show();

	        Rectangle r = new Rectangle();
	        r.draw();
	        r.show();
	    }
	}
