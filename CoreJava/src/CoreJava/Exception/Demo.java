package CoreJava.Exception;

public class Demo {

	public static void check() {
		try {
		String s=null;
		s.substring(2);
		}catch(NullPointerException nlp) {
			System.out.println("Null pointer exception");
		}
		try {
			int a=5/0;
		}catch(ArithmeticException nlp) {
			System.out.println("Arithmetic exception");
		}
		try {
			int[] arr= {1,2,3};
			arr[5]=6;
		}catch(ArrayIndexOutOfBoundsException nlp) {
			System.out.println(" Array index out of bounds exception");
		}
		try {
			String s="12rt";
			s.charAt(10);
		}catch(StringIndexOutOfBoundsException nlp) {
			System.out.println(" String index out of bounds exception");
		}
	}
	public static void main(String[] args) {
	   
          check();
	}

}
