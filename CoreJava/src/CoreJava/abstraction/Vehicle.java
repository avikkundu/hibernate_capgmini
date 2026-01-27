package CoreJava.abstraction;

public interface Vehicle {
	
	void type();
	void price();
	
	default void display() {
		System.out.println("Testing");
	}

}
