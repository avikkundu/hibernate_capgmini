package CoreJava;

class Vehicle {
	
	String brand;
	String color;
	double price;
	
	

}
public class Bike extends Vehicle{
	Bike(String brand,String color,double price){
		this.brand=brand;
		this.color=color;
		this.price=price;
	}
	public void printVehicle() {
		System.out.println(brand);
		System.out.println(color);
		System.out.println(price);
				
	}
	public static void main(String[] args) {
	    Bike bike=new Bike("BMW","black",200000);
	    bike.printVehicle();
	}
}
