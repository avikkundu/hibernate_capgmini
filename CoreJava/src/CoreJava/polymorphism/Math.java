package CoreJava.polymorphism;

public class Math {
    
	public static void add(int a,int b) {
		System.out.println("2 int type");
		System.out.println(a+b);
	}
	public static void add(int a,int b,int c) {
		System.out.println("3 int type");
		System.out.println(a+b+c);
	}
	public static void add(float a,float b) {
		System.out.println("2 float type");
		System.out.println(a+b);
	}
	public static void add(double a,double b) {
		System.out.println("2 double type");
		System.out.println(a+b);
	}
	
	public static int add(int a,int b,int c,int d) {
       return a+b+c+d;
	}
	public float add(int a,int b,float f) {
		return a+b+f;
	}
	public static void main(String[] args) {
		
		Math.add(2, 3);
		Math.add(2, 3,5);
		Math.add(2.2f, 3.5f);
		Math.add(2.3, 3.6);
		
		System.out.println("Added int value :"+Math.add(2, 4, 5, 7));
		Math ob=new Math();
		System.out.println(ob.add(5, 7, 3.5f));

	}

}
