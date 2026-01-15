package CoreJava.inheritance;

public class Helper{
	
	public static void getVehicle(Vehicle v) {
		if (v instanceof Car) {
			Car c=(Car)v;
			c.number_of_passengers();
		}else if(v instanceof Bike) {
			Bike b=(Bike)v;
			b.topSpeed();
		}else if(v instanceof Train) {
			Train t=(Train)v;
			t.travel();
		}
	}

}
