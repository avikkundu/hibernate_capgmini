package CoreJava;
import java.util.Scanner;

public class PrintNumbers {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        int  n=sc.nextInt();
        
        int i=1;
        while(i<=n) {
        	System.out.println(i);
        	i++;
        }
        i=n;
        while(i>=1) {
        	System.out.println(n);
        	i--;
        }
        i=1;
        while(i<=n) {
        	if(i%2==0)System.out.println(i);
        	i++;
        }
        
        ////do-while
        i=1;
        do {
        System.out.println(i);
        i++;
        }while(i<=n);
        
        i=n;
        do {
        	System.out.println(i);i--;
        }while(i>=1);
        
        //sum from 1 to n;
        int sum=0;
        i=1;
        do {
        	sum+=i;
        	i++;
        }while(i<=n);
        System.out.println("sum : "+sum);
        
        //sum of digits
        n=sc.nextInt();
        
        sum=0;
        while(n>0) {
        	sum+=n%10;
        	n/=10;
        }
        System.out.println("Sum of digits: " +sum);
        
        //count of factors for 30
        
        System.out.println("count of factors of 30");
        n=30;
        int count=0;
        
        for( i=1;i<=30;i++) {
        	if(n%i==0)count++;
        }
        
        System.out.println("Count :: "+count);
        
        //prime number checking
        n=sc.nextInt();
        
        boolean isPrime=true;
        
        for(i=2;i<=n/2;i++)
        {
        	if(n%i==0)isPrime=false;
        }
        System.out.println("Prime check result :  "+isPrime);
       
        
	}

}
