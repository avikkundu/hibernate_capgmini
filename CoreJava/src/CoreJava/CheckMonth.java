package CoreJava;
import java.util.*;

public class CheckMonth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//check for valid month;
		Scanner sc=new Scanner(System.in);
		int month=sc.nextInt();
		
		if(month>=1 && month<=12)System.out.println("Valid month digit");
		else System.out.println("Not a valid month");
		
		//check for single digit.
		System.out.println("Enter a number");
		int n=sc.nextInt();
		
		if(n>=-9 && n<=9)System.out.println("Number entered is single digit");
		else System.out.println("Number entered is not single digit");
		
		///entered number is divisible by 3 or 5.
		int number=sc.nextInt();
		if(number%3==0 && number%5==0)System.out.println("Number is divisible by 5 and 3");
		else System.out.println("Not divisible 3 and 5");
		
		
		//convert to small case and vice versa
		
		System.out.println("Enter a alphabet to convert into small case");
		char c=sc.next().charAt(0);
		
		System.out.println((char)(c+32));
		
		System.out.println("Enter a alphabet to convert to Capital");
		c=sc.next().charAt(0);
		System.out.println((char)(c-32));
		
		//count number of digits in a number
		System.out.println("Enter a number to count number of digits");
		n=sc.nextInt();
		
		int count=0;
		while(n>0) {
			n/=10;count++;
		}
		System.out.println("No. of digits : "+count);
		
		//count of odd and even digits
		n=sc.nextInt();
		int odd_count=0,even_count=0;
		
		while(n>0) {
			int r=n%10;
			if(r%2==0)even_count++;
			else odd_count++;
			n/=10;
		}
		
		System.out.println("No of odd digits "+odd_count);
		System.out.println("No. of even digits "+even_count);
		
		
		//count no. of 0s in number
		System.out.println("Enter number to count number of 0s");
		n=sc.nextInt();
		count=0;
		while(n>0) {
			if(n%10==0)count++;
			n/=10;
		}
		System.out.println("Count of 0 is "+count);
		
		//average of digits
		
		System.out.println("Enter a number to find average of digits");
		n=sc.nextInt();
		double average=0.0;
		int sum=0;count=0;
		
		while(n>0) {
			count++;
			sum+=(n%10);
			n/=10;
		}
		average=(double)sum/count;
		System.out.println("Average of digits is "+average);
		
		//Palindrome number checking
		System.out.println("Enter a number to check for palindrome");
		n=sc.nextInt();
		
		int copy=n,rev=0;
		while(copy>0) {
			rev=rev*10+(copy%10);
			copy/=10;
		}
		if(rev==n)System.out.println("Palindrome number");
		else System.out.println("Not a palindrome number");
		
		//count of divisors of 3.
		
		System.out.println("Enter n to count for divisors of 3");
		n=sc.nextInt();
		count=0;
		
		for(int i=1;i<=n;i++) {
			if(i%3==0)count++;
		}
		System.out.println("No of divisor of 3 till n is "+count);
		
		//expression execution
		
		int a=5;int b=10;
		a+=2;b/=2;
		a=a++ + --a + --a+ --a +b++ +b--;
		b=b++ + a--+ a++ + ++b;
		
		System.out.println(a);
		System.out.println(b);
		

	}

}
