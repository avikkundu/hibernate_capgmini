package CoreJava.polymorphism;

public class Employee {
	//id,name,salary,department
	
	private int id;
	private String name;
	private double salary;
	private String department;
	
	Employee(int id){
		this.id=id;
	}
	Employee(int id,String name){
		this(id);
		this.name=name;
	}
	Employee(int id,String name,double salary){
		this(id,name);
		this.salary=salary;
	}
	Employee(int id,String name,double salary,String department){
		this(id,name,salary);
		this.department=department;
	}
	

	public static void main(String[] args) {
		
		Employee emp=new Employee(1);
		Employee emp2=new Employee(2,"Test");
		Employee emp3=new Employee(3,"Test 2",12205.3);
		Employee emp4=new Employee(4,"Test 3",123654.36,"HR");
		
		System.out.println(emp.id);
		System.out.println(emp2.id+" "+emp2.name);
		System.out.println(emp3.id+" "+emp3.name+" "+emp3.salary);
		System.out.println(emp4.id+" "+emp4.name+" "+emp4.salary+" "+emp4.department);

	}

}
