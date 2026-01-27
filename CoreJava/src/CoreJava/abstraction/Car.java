package CoreJava.abstraction;

public class Car implements Vehicle{

	@Override
	public void type() {
		System.out.println("Petrol");
		
	}

	@Override
	public void price() {
		System.out.println("Price is 3000000");
		
	}
	

}
