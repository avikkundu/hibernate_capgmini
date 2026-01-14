package CoreJava;
import java.util.*;

public class ConditionalStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		int a=5,b=6,c=10;
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		if(a>b && a>c)System.out.println(a);
		else if(b>c)System.out.println(b);
		else
			System.out.println(c);
		
		if(a>b && a>c)System.out.println(a);
		else {
			if(b>c)System.out.println(b);
			else
				System.out.println(c);
		}
		
		//biggest of 4
		int d=sc.nextInt();
		if(a>b && a>c && a>d)System.out.println(a);
		if(b>a && b>c && b>d)System.out.println(b);
		if(c>b && c>a && c>d)System.out.println(c);
		if(d>b && d>c && d>a)System.out.println(d);
		
		
	}

}
