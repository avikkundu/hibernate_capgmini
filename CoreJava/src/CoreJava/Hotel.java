package CoreJava;

public class Hotel {

	public static void server() {
		System.out.println("Serving food");
	}
	public static void chef() {
		System.out.println("Cooking food");
	}
	public static void cashier() {
		System.out.println("Counting money");
	}
	public static void main(String[] args) {
		System.out.println("Inside main");
		server();chef();cashier();
		System.out.println("Main end");

	}

}
