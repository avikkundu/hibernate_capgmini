package CoreJava;

public class Program {
    
	public static void palin(int n) {
		
		int copy=n,rev=0;
		while(copy>0) {
			rev=rev*10+(copy%10);
			copy/=10;
		}
		if(rev==n)
		System.out.println("Palindrome");
		else System.out.println("Not a palindrome");
	}
	public static void isPrime(int n) {
		
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				System.out.println("Not a prime number");
				return;
			}
		}

	    System.out.println("Prime number");
	}

}
