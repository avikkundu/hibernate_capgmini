package CoreJava.aggregation;

public class Engine {
	
	private int fuel;
	private String cc;
	public int getFuel() {
		return fuel;
	}
	public void setFuel(int fuel) {
		this.fuel = fuel;
	}
	public String getCc() {
		return cc;
	}
	public void setCc(String cc) {
		this.cc = cc;
	}
	@Override
	public String toString() {
		return "Engine [fuel=" + fuel + ", cc=" + cc + "]";
	}
	
}
