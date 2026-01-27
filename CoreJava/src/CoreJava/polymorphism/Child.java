package CoreJava.polymorphism;

class Parent {
	
	public void home() {
		System.out.println("blue");
	}

}
public class Child extends Parent{
	
	@Override
	public void home() {
		System.out.println("red");
	}
	
	public static void home2() {
		System.out.println("Child static method");
	}
}
