package CoreJava.Exception;

public class Example {

	public static int m1() {
		try {
			throw new NullPointerException();
			
		}catch(NullPointerException e) {
			System.out.println("handled");
			
		}finally {
			System.out.println("clean up process");
		}
		return 9;
	}
	public static void main(String[] args) {
		System.out.println("Hi");
		try {
			Thread.sleep(3000);
		}catch(InterruptedException e) {
			System.out.println("Interrupted exception");
		}finally {
			System.out.println("Finally block");
		}
		System.out.println("Bye");
		System.out.println(m1());
		
	}

}
