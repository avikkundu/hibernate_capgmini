package CoreJava.abstraction;

public class CalciChild1 extends Calculator{
	
	@Override
	public int add(int a,int b) {
		return a+b;
	}
	
	public void m1() {
		System.out.println("Child method");
	}
	public static void main(String[] args) {
		CalciChild1 ob=new CalciChild1();
		
		System.out.println(ob.add(2, 5));
		
		ob.m1();
		//((Calculator)ob).m1();
	}

}
