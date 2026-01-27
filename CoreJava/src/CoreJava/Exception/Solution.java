package CoreJava.Exception;

public class Solution {

	public static void display(Employee e) {
		System.out.println("Employee Details :: ");
		System.out.println(e.getId()+" "+e.getName()+" "+e.getRole()+e.getSalary());
	}
	public static void main(String[] args) throws InvalidSalaryException {
		
		HR hr=new HR(123,"Test hr","HR");
		Employee e=hr.createEmployee(456, "Test intern", "sde intern","contract");
		hr.setSalary(0, e);
		display(e);
        
		Employee e2=hr.createEmployee(568, "Test permanent employee", "sde 2", "permanent");
		hr.setSalary(5000000, e2);
		display(e2);
		
		
	}

}

abstract class Employee {
	private int id;
	private String name;
	private String role;
	private double salary;
	public Employee(int id, String name, String role) {
		super();
		this.id = id;
		this.name = name;
		this.role = role;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary,Employee e2)throws InvalidSalaryException {
		if(this.role!="HR")throw new UnauthorizedAccessException("Salary cannot be updated");
		e2.salary = salary;
	}
}

class Intern extends Employee implements Payroll{
	public Intern(int id,String name,String role) {
		super(id,name,role);
	}

	@Override
	public void calcSalary() {
		 System.out.println("Intern  payroll");
		
	}
}
class PermanentEmployee extends Employee implements Payroll{

	public PermanentEmployee(int id, String name, String role) {
		super(id, name, role);
		
	}

	@Override
	public void calcSalary() {
	  System.out.println("Permanent employee payroll");
		
	}
	public void setSalary(double amount,Employee e)throws InvalidSalaryException {
		super.setSalary(amount, e);
		
	}
	
}
class HR extends PermanentEmployee{
	HR(int id,String name,String role){
		super(id,name,role);
	}
	
	public Employee createEmployee(int id,String name,String role,String type) {
		if(type=="contract") {
			return new Intern(id,name,role);
		}else
			return new PermanentEmployee(id,name,role);
	}
	public void setSalary(double amount,Employee e)throws InvalidSalaryException {
		if(amount<0)
			throw new InvalidSalaryException("Invalid salary exception");
		super.setSalary(amount, e);
		
	}
}

class UnauthorizedAccessException extends RuntimeException{
	
	public UnauthorizedAccessException(String message) {
		super(message);
	}
	
}

class InvalidSalaryException extends Exception{
	public InvalidSalaryException(String message) {
		super(message);
	}
}

interface Payroll{
	void calcSalary();
}
