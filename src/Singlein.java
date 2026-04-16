class A{
	int x=20;
	A(){
		System.out.println("inside parent class");
	}
	void show() {
		
		System.out.println("Hello Class A");
		
	}
}
class B extends A{
	B(){
		super();
		System.out.println("inside child class");
	}

	void Display () {
		System.out.println(super.x);
		System.out.println("Hello Class B");
		System.out.println("Class B inside");
	System.out.println("main method");
	System.out.println("ckass b fg");
		
		
	}
}
//class C extends A{
	//void Displays () {
		//System.out.println("Hello Class C");
		
	//}
//}


public class Singlein {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		B obj=new B();
		obj.Display();
		obj.show();
		
	}

}
