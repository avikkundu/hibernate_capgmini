package CoreJava.abstraction;

public class Person {
	
	private Vehicle v;
	private Animal a;
	
	public void setVehicle(Vehicle v) {
		this.v=v;
	}
	public void setAnimal(Animal a) {
		this.a=a;
	}
	public Animal getAnimal() {
		return a;
	}
	public Vehicle getVehicle() {
		return v;
	}
	

}
