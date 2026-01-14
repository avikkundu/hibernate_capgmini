package CoreJava;

public class Tea {
    
	private String brand;
	private double weight;
	private String colour;
	
	
	public Tea(String brand, String color, double weight) {
		super();
		this.brand = brand;
		this.weight = weight;
		this.colour = color;
	}


	public String getBrand() {
		return brand;
	}


	public void setColor(String colour) {
		if(colour.equals("") || colour==null) {
			System.out.println("Invalid colour");
			return;
		}
		this.colour = colour;
	}


	public double getWeight() {
		return weight;
	}


	public void setBrand(String brand) {
		this.brand = brand;
	}


	public String getColor() {
		return colour;
	}


	public void setWeight(int weight) {
		if(weight<0) {
			System.out.println("Invalid weight");
		    return;
		}
		this.weight = weight;
	}


	public static void main(String[] args) {
		
		Tea ob=new Tea("Darjelling tea","Tata",100.20);
		System.out.println("Tea name : "+ob.getBrand()+" Color : "+ob.getColor()+" Weight "+ob.getWeight());

	}

}
