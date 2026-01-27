package CoreJava.abstraction;

public class Dog implements Animal{

	@Override
	public void sound() {
		System.out.println("Dog");
		
	}

	@Override
	public void color() {
		System.out.println("Dog colour");
		
	}

}
