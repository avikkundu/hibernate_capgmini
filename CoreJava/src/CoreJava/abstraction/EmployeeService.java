package CoreJava.abstraction;

public interface EmployeeService {
	
	Employee2[] getHighSalaryEmployees(Employee2[] employee,double minSalary);
	double calculateAverageSalary(Employee2[] employee);
	double calculateAverageSalary(Employee2[] employee,String department);
	Employee2 getTopPaidEmployee(Employee2[] employees);
	Employee2 getTopPaidEmployeeByDepartment(Employee2[] employees,String department);
	

}
