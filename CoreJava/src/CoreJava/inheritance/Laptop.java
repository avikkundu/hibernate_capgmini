package CoreJava.inheritance;

public class Laptop extends Product{

	int price;
	String processor;
	
	Laptop(String brand,int price,String processor){
		super(brand);
		this.price=price;
		this.processor=processor;
	}
	void display() {
		System.out.println("Brand :: "+this.brand);
	}
	public static void main(String[] args) {
		Laptop laptop=new Laptop("Dell",50000,"Nvidia");
		System.out.println(laptop.brand+" "+laptop.price+" "+laptop.processor);
	}
}
