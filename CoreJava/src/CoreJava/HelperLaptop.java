package CoreJava;

public class HelperLaptop {

	public static Laptop createLaptop(String brand,int price) {
		Laptop l=new Laptop(brand,price);
		return l;
	}
	public static Laptop verifyPrice(String brand,int price) {
		if(brand.equals("HP") && price>=10000 && price<=50000) {
			return new Laptop("HP",price);
		}
		else if(brand.equals("Dell") && price>20000 && price<=75000) {
			return new Laptop("Dell",price);
		}else {
			return null;
		}
	}
}
