package CoreJava;
import java.util.*;
public class Schedule {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter day");
        String day=sc.next();
        
        switch(day.toLowerCase()) {
        case "monday","thursday","wednesday":System.out.println("English");break;
        case "tuesday","saturday":System.out.println("Java");break;
        case "friday":System.out.println("SQL");break;
        default:System.out.println("Wrong input");
        }
	}

}
