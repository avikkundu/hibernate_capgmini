package CoreJava.abstraction;

public class EmployeeServiceImplementation implements EmployeeService{

	@Override
	public Employee2[] getHighSalaryEmployees(Employee2[] employee, double minSalary) {
		Employee2[] std=new Employee2[employee.length];
		int index=0;
		
		for(Employee2 e:employee) {
			if(e.salary>=minSalary) {
				std[index++]=e;
			}
		}
		return std;
	}

	@Override
	public double calculateAverageSalary(Employee2[] employee) {
		
		double sum=0;
		
		for(Employee2 s:employee)sum+=s.salary;
		
		return sum/employee.length;
	}

	@Override
	public Employee2 getTopPaidEmployee(Employee2[] employees) {
		Employee2 me=employees[0];
		for(Employee2 e:employees) {
			if(e.salary>me.salary) {
				me=e;
			}
		}
		return me;
	}

	@Override
	public double calculateAverageSalary(Employee2[] employee, String department) {
		
		double sum=0;
		int count=0;
		for(Employee2 emp:employee) {
			if(emp.department.equalsIgnoreCase(department))
				{sum+=emp.salary;count++;}
		}
		return sum/count;
	}

	@Override
	public Employee2 getTopPaidEmployeeByDepartment(Employee2[] employees, String department) {
		
		Employee2 ans=null;
		double max_salary=0;
		for(Employee2 emp:employees)  {
			if(emp.department.equalsIgnoreCase(department) && emp.salary>max_salary) {
				max_salary=emp.salary;
				ans=emp;
				
			}
			
		}
		return ans;
	}

}
