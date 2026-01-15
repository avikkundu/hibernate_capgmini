package CoreJava.inheritance;

public class Mobile extends Product{
	
	int price;
	String sim;
	
	Mobile(String brand,int price,String sim){
		super(brand);
		this.price=price;
		this.sim=sim;
	}
	void display() {
		System.out.println("Brand :: "+this.brand);
	}
	public static void main(String[] args) {
		Mobile mobile=new Mobile("Samsung",50000,"ARM processor");
		System.out.println(mobile.brand+" "+mobile.price+" "+mobile.sim);
	}

}
