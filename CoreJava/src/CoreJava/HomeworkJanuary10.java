package CoreJava;
import java.util.*;

public class HomeworkJanuary10 {

	private static boolean isLeapYear(int year) {
		if( (year%4==0 && year%100!=0) || (year%400==0) ) {
			return true;
			
		}else {
			return false;
			
		}
		
	}
	public static boolean checkDigiCount(int num) {
		int odd_count=0,even_count=0;
		
		while(num>0) {
			int b=num%10;
			if(b%2==0)even_count++;
			else odd_count++;
			num/=10;
		}
		
		return odd_count==even_count;
		
	}
	
	public static String checkPalin(int num) {
		int copy=num,rev=0;
		while(num>0) {
			int r=num%10;
			rev=rev*10+r;
			num/=10;
		}
		if(rev==copy)return "Good";
		else return "Bad";
	}
	public static int fact(int num) {
		int fact=1;
		for(int i=1;i<=num;i++)fact*=i;
		return fact;
	}
	public static boolean checkStrong(int num)
	{
		int sum=0,copy=num;
		while(copy>0) {
			sum+=fact(copy%10);
			copy/=10;
		}
		return num==sum;
	}
	public static boolean checkXylem(int num) {
		
		int side_sum=0,mid_sum=0,copy=num;
		side_sum+=copy%10;
		copy/=10;
		
		while(copy>=10) {
			mid_sum+=copy%10;
			copy/=10;
		}
		side_sum+=copy;
		
		return side_sum==mid_sum;
		
	}
	public static boolean checkDisarium(int num) {
		int copy=num,count=0;
		
		while(copy>0) {
			count++;copy/=10;
		}
		int p=0;
		
		copy=num;
		
		while(copy>0) {
			p+=Math.pow(copy%10, count);
			copy/=10;
		}
		
		return p==num;
	}
	public static String toBinary(int num) {
		
		String ans="";
		while(num>0) {
			int r=num%2;
			ans=""+r+ans;
			num/=2;
		}
		return ans;
	}
	public static int toDecimal(int num) {
		int ans=0,p=0;
		while(num>0) {
			int t=num%10;
			ans+=t*(int)Math.pow(2, p);
			p++;
			num/=10;
		}
		return ans;
	}
	public static int count_of_set_bits(int num) {
		int ans=0;
		for(int i=0;i<32;i++) {
			if(((1<<i)&num) !=0)ans++;
		}
		return ans;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//check for leap year
		
		System.out.println("Enter a year for leap year checking");
		int year=sc.nextInt();
		
		boolean ans=isLeapYear(year);
		if(ans)System.out.println("Leap Year");
		else System.out.println("Not a leap year.");
		
		//return true if count of even and odd digits are same
		System.out.println("Enter a number");
		int num=sc.nextInt();
		
		ans=checkDigiCount(num);
		System.out.println(ans);
		
		//return good if palindrome or bad if not;
		System.out.println("Enter a number to check for palindrome");
		num=sc.nextInt();
		
		String result=checkPalin(num);
		System.out.println(result);
		
		//Strong no. :check if a number is strong, 
		//you calculate the factorial of each digit,
		//sum them up, and see if the total matches the original number
		
		System.out.println("Enter a number to check for strong number");
		num=sc.nextInt();
		if(checkStrong(num)==true)
			System.out.println("It is a strong number");
		else
			System.out.println("It is not a strong number");
        
		/*Xylem Number if the sum of its first and last digits equals
		 *  the sum of its middle digits (e.g., 12326: 1+6 = 7; 2+3+2 = 7). 
		 *  If the sums don't match, it's a Phloem Number (e.g., 761312: 7+2=9; 6+1+3+1=11).
		 **/
		
		System.out.println("Enter a number to check for xylem and phloem");
		num=sc.nextInt();
		if(checkXylem(num))System.out.println("Xylem number");
		else System.out.println("Phloem number");
		
		/*A Disarium number is a number where the sum of its digits, 
		 * each raised to the power of its position (from left to right, starting at 1), 
		 * equals the original number itself
		 **/
		
		System.out.println("Enter a number to check for disarium");
		num=sc.nextInt();
		if(checkDisarium(num))System.out.println("Disarium number");
		else System.out.println("Not a disarium number");
		
		//Convert decimal to binary and vice versa
		System.out.println("Enter a number to convert to binary from decimal");
		num=sc.nextInt();
		
		System.out.println("Binary form : "+toBinary(num));
		System.out.println("Enter a number to convert to decimal from binary");
		num=sc.nextInt();
		
		System.out.println("Deciaml form : "+toDecimal(num));
		
		//decimal to  octal 
		System.out.println("Enter a number to convert from decimal to octal");
		num=sc.nextInt();
		
		System.out.println("Octal form : "+Integer.toOctalString(num));
		
		//decimal to hexadecimal
		System.out.println("Enter a number to convert from decimal to hexadecimal");
		num=sc.nextInt();
		
		System.out.println("Hexadecimal form "+Integer.toHexString(num));
		
		//count no. of set bits in a number
		System.out.println("Enter a number to count number of set bits");
		num=sc.nextInt();
		
		System.out.println("No. of set bits "+count_of_set_bits(num));
		
	}

}
