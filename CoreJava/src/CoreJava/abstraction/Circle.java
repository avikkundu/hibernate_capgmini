package CoreJava.abstraction;

public class Circle extends Shape{

	@Override
	public double area(int r,int r2) {
		return 3.14*r*r2;
	}
	public static void main(String[] args) {
		
		Circle ob=new Circle();
		ob.display(ob.area(5, 5));

	}
}
