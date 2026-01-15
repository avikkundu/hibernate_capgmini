package CoreJava.aggregation;

public class Car {
	
	private int id;
	private String colour;
	private String brand;
	private Engine engine;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getColour() {
		return colour;
	}
	public void setColour(String colour) {
		this.colour = colour;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public Engine getEngine() {
		return engine;
	}
	public void setEngine(Engine engine) {
		this.engine = engine;
	}
	
	public static void main(String[] args) {
		Car car=new Car();
		car.setBrand("Tata");
		car.setColour("black");
		car.setId(12);
		
		Engine engine=new Engine();
		engine.setCc("250cc");
		engine.setFuel(50);
		
		car.setEngine(engine);
		
		System.out.println(car);
	}
	@Override
	public String toString() {
		return "Car [id=" + id + ", colour=" + colour + ", brand=" + brand + ", engine=" + engine + "]";
	}

}
