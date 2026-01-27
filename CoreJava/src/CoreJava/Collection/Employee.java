package CoreJava.Collection;

import java.util.ArrayList;
import java.util.List;

public class Employee {

	int id;
	int salary;
	String name;
	String department;
	
	public String toString() {
		return "id :"+id+" name : "+name+" salary : "+salary+" department : "+department;
	}
	public Employee(int id, int salary, String name, String department) {
		super();
		this.id = id;
		this.salary = salary;
		this.name = name;
		this.department = department;
	}
	
	static List<Employee> getEmployeeBySalary(ArrayList<Employee> emp) {
		
		List<Employee> list=new ArrayList<>();
		System.out.println("Salary above 5000");
		for(Employee e:emp) {
			if(e.salary>5000) {
				list.add(e);
				System.out.println(e);
			}
		}
		return list;
	}
	static List<Employee> getEmployeeByDepartment(ArrayList<Employee> emp) {
		
		List<Employee> list=new ArrayList<>();
		System.out.println("Employee by department: development");
		for(Employee e:emp) {
			if(e.department.equals("development")) {
				System.out.println(e);
				list.add(e);
			}
		}
		return list;
	}
	public static void main(String[] args) {
		ArrayList<Employee> arr=new ArrayList<>();
		arr.add(new Employee(1,5000,"emp 1","development"));
		arr.add(new Employee(2,8000,"emp 2","development"));
		arr.add(new Employee(3,6000,"emp 3","hr"));
		arr.add(new Employee(4,9000,"emp 4","hr"));
		arr.add(new Employee(5,12000,"emp 5","development"));
		
		getEmployeeByDepartment(arr);
		getEmployeeBySalary(arr);
	}
	
}
