package CoreJava;

import java.util.Scanner;

public class ReturnCalculator {

	public static int add(int a, int b) {
		// System.out.println(a+b);
		return a + b;
	}

	public static int subtract(int a, int b) {
		// System.out.println(a-b);
		return a - b;
	}

	public static int multiply(int a, int b) {
		// System.out.println(a*b);
		return a * b;
	}

	public static int divide(int a, int b) {
		// System.out.println(a/b);
		return a / b;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter 2 numbers");
		int a = sc.nextInt();
		int b = sc.nextInt();

		System.out.println("Enter symbol +,-,*,/");
		char c = sc.next().charAt(0);
		switch (c) {
		case '+':
			System.out.println(add(a, b));
			break;
		case '-':

			System.out.println(subtract(a, b));
			break;
		case '*':
			System.out.println(multiply(a, b));
			break;
		case '/':
			System.out.println(divide(a, b));
			break;
		default:
			System.out.println("No matched operation found!");
		}
                     
	}

}
