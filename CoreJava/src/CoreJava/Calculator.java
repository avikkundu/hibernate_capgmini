package CoreJava;
import java.util.*;

public class Calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        
        int a=sc.nextInt();
        int b=sc.nextInt();
        
        char c=sc.next().charAt(0);
        switch(c) {
        case '+':
        	System.out.println("Addition "+(a+b));
        	break;
        case '-':
        	System.out.println("Substraction "+(a-b));
        	break;
        case '*':
        	System.out.println("Multiply : "+(a*b));
           break;
        case '/':
        	System.out.println("Divide "+(a/b));
        	break;
        default:
        	System.out.println("No matched operation found!");
        }
	}

}
