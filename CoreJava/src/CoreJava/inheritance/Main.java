package CoreJava.inheritance;

public class Main {

	public static void main(String[] args) {
		Vehicle vehicle=new Car();
		Vehicle vehicle2=new Bike();
		Vehicle vehicle3=new Train();
		
		Helper.getVehicle(vehicle);
		Helper.getVehicle(vehicle2);
		Helper.getVehicle(vehicle3);
		
		//
		
		//Train tn=(Train)vehicle;
		


	}

}
