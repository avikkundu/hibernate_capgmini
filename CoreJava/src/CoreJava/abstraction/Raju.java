package CoreJava.abstraction;

 abstract class Employee {

	int id;
	String name;
	
	public Employee(int id,String name) {
		this.name=name;
		this.id=id;
	}
	public Employee() {
		
	}
}

public class Raju extends Employee{
	double sal;
	
	public Raju(int id,String name,double salary) {
		super(id,name);
		sal=salary;
		
	}
	public void display() {
		System.out.println(name+","+id+" , "+sal);
	}
	public static void main(String[] args) {
		Raju r=new Raju(10,"Raju",10000);
		r.display();
	}
}
