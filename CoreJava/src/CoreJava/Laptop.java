package CoreJava;

public class Laptop {
	
	private String brand;
	private int price;
	
	public Laptop(String brand,int price) {
		this.brand=brand;
		this.price=price;
	}
	
	public Laptop() {
		this.brand="default";
		this.price=0;
	}
	
	public void comparePrice(Laptop laptop) {
		if(this.price>laptop.price)System.out.println(this.brand+" has higher price");
		else System.out.println(laptop.brand +" has higher price");
	}
	
	

	public static void main(String[] args) {
		
	}

}
