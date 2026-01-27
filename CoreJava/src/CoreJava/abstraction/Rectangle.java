package CoreJava.abstraction;

public class Rectangle extends Shape{


	@Override
	public double area(int l,int b) {
		return l*b;
	}
	public static void main(String[] args) {
	
		Rectangle ob=new Rectangle();
		ob.display(ob.area(5, 6));

	}

}
