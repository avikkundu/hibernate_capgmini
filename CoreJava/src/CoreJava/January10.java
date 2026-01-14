package CoreJava;

import java.util.*;

public class January10 {

	public static long power(int base, int expo) {
		long ans = 1;
		for (int i = 1; i <= expo; i++) {
			ans = ans * base;
		}
		return ans;
	}

	public static int count(int n) {
		int count = 0;
		while (n > 0) {
			n /= 10;
			count++;
		}
		return count;
	}

	public static boolean armstrong(int n) {
		int digi = count(n);
		long sum = 0;

		int copy = n;

		while (copy > 0) {
			sum += power(copy % 10, digi);
			copy /= 10;
		}
		return n == sum;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int base = sc.nextInt();
		int expo = sc.nextInt();
		System.out.println("Answer " + power(base, expo));

		System.out.println("Enter a number for digit count using method");
		int num = sc.nextInt();
		System.out.println("Count of digits " + count(num));

		System.out.println("Check for armstrong number");
		System.out.println("Enter a number");
		num = sc.nextInt();

		System.out.println("Is armstrong " + armstrong(num));
	}

}
