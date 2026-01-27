package CoreJava.abstraction;

public class PersonDriver {

	public static void main(String[] args) {
		
		Person p =new Person();
		
		p.setVehicle(new Car());
		
		Vehicle v2=p.getVehicle();
		
		p.setAnimal(new Cat());
		
		Animal a2=p.getAnimal();
		
		a2.color();a2.sound();
		
		v2.type();v2.price();v2.display();

	}

}
