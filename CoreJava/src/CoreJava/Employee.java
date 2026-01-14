package CoreJava;

public class Employee {

	int id;
	String name;
	double salary;
	
	void display() {
		System.out.println(id+" "+name+" "+salary);
	}
	public static void main(String[] args) {
		Employee ob=new Employee();
		Employee ob2=new Employee();
		ob2.id=10;
		ob2.name="Raju";
		ob2.salary=123.45;
		ob.display();ob2.display();

	}

}
