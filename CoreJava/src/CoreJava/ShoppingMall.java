package CoreJava;

public class ShoppingMall {
    
	private String name;
	private String location;
	private int number_of_stores;
	
	
	public ShoppingMall(String name, String location, int number_of_stores) {
		super();
		this.name = name;
		this.location = location;
		this.number_of_stores = number_of_stores;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		if(name.equals("") || name==null) {
			System.out.println("Invalid name");
			return;
		}
		this.name = name;
	}


	public String getLocation() {
		return location;
	}


	public void setLocation(String location) {
		this.location = location;
	}


	public int getNumber_of_stores() {
		return number_of_stores;
	}


	public void setNumber_of_stores(int number_of_stores) {
		if(number_of_stores<0) {
			System.out.println("Invalid number of stores");
		    return;
		}
		this.number_of_stores = number_of_stores;
	}


	public static void main(String[] args) {
		
		ShoppingMall ob=new ShoppingMall("South City Mall","South Kolkata",100);
		System.out.println("Shopping Mall name : "+ob.getName()+" location : "+ob.getLocation()+" Total number of stores "+ob.getNumber_of_stores());

	}

}
