package CoreJava;

public class Laptop {
	
	private String brand;
	private int price;
	
	public Laptop(String brand,int price) {
		this.brand=brand;
		this.price=price;
	}
	public void comparePrice(Laptop laptop) {
		if(this.price>laptop.price)System.out.println(this.brand+" has higher price");
		else System.out.println(laptop.brand +" has higher price");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Laptop l1=new Laptop("HP",50000);
		Laptop l2=new Laptop("Dell",60000);
		l1.comparePrice(l2);

	}

}
