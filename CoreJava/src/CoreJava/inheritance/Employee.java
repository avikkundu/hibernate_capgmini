package CoreJava.inheritance;

public class Employee extends Human{

	int id;
	int salary;
	
	Employee(String name,int age,char gender,int id,int salary){
		super(name,age,gender);
		this.id=id;
		this.salary=salary;
	}
}
