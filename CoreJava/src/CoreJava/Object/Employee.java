package CoreJava.Object;

import java.util.Objects;

public class Employee {

	private int id;
	private double salary;
	
	public Employee(int id,double salary) {
		this.id=id;
		this.salary=salary;
	}
	public String toString() {
		return "id : "+id+" salary : "+salary;
	}
	public boolean equals(Object o) {
		if(this==o)return true;
		if(o==null || o.getClass()!=this.getClass())return false;
		return ((Employee)o).id==this.id;
	}
	public int hashCode() {
		return Objects.hash(id,salary);
	}
	public static void main(String[] args) {
		
		Employee[] emp=new Employee[3];
		emp[0]=new Employee(1,12000);
		emp[1]=new Employee(2,18000);
		emp[2]=new Employee(1,15000);
		
		System.out.println(emp[0].equals(emp[2]));
		
		for(int i=0;i<3;i++)System.out.println(emp[i].hashCode());
		for(int i=0;i<3;i++)System.out.println(emp[i]);
		

	}

}
