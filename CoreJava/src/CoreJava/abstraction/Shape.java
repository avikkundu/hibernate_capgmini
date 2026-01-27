package CoreJava.abstraction;

public abstract class Shape {
	
	public abstract double area(int l,int b);
	
	public void display(double area) {
		System.out.println("Area "+area);
	}

}
