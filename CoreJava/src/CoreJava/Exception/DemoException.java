package CoreJava.Exception;

public class DemoException {

	public static void main(String[] args) {
		try {
			System.out.println(7/0);
		}catch(ArithmeticException e) {
			e.printStackTrace();
		}

	}

}
