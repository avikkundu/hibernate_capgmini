package CoreJava;
import java.util.Scanner;
public class Person {

	
	byte  emp_type;
 	short age;
	int   id;
	long  phone_number;
	
	float   points;
	double  salary;
	
	boolean isPresent;
	char  gender;
	
	String name;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Person person=new Person();
		System.out.println("Initial :: ");
		System.out.println(person.name+" "+person.age+" "+ person.emp_type+" "+person.gender+" "+person.id+" "+person.isPresent+" "+person.phone_number+" "+person.points+" "+person.salary);
		
		Scanner sc=new Scanner(System.in);
		
		person.age=sc.nextShort();
		person.emp_type=sc.nextByte();
		person.id=sc.nextInt();
		person.phone_number=sc.nextLong();
		person.points=sc.nextFloat();
		person.salary=sc.nextDouble();
		person.isPresent=sc.nextBoolean();
		person.gender=sc.next().charAt(0);
		System.out.println("Enter Name ");
		person.name=sc.nextLine();
		System.out.println("Enter Name ");
		person.name=sc.nextLine();
		
		System.out.println("Final :: ");
		System.out.println(person.name + " "+person.age+" "+ person.emp_type+" "+person.gender+" "+person.id+" "+person.isPresent+" "+person.phone_number+" "+person.points+" "+person.salary);
		

	}

}
