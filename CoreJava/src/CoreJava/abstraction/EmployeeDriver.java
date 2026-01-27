package CoreJava.abstraction;

public class EmployeeDriver {

	public static void main(String[] args) {
		
		Employee2[] emp=new Employee2[3];
		emp[0]=new Employee2(25000,"Test 1","IT");
		emp[1]=new Employee2(35000,"Test 2","IT");
		emp[2]=new Employee2(45000,"Test 3","CS");
		
		EmployeeServiceImplementation empservice=new EmployeeServiceImplementation();
		
		Employee2[] e=empservice.getHighSalaryEmployees(emp, 10000);
		
		for(Employee2 tr:e)System.out.println(tr.name);
		
        double d=empservice.calculateAverageSalary(emp);
        System.out.println(d);
        Employee2 e2=empservice.getTopPaidEmployee(emp);
        System.out.println(e2.name);
        
        System.out.println("By department");
        Employee2 e3=empservice.getTopPaidEmployeeByDepartment(emp, "IT");
        System.out.println(e3.name+" , "+e3.salary+" , "+e3.department);
        System.out.println("Average salary by department : "+empservice.calculateAverageSalary(emp,"IT"));
        System.out.println("Average salary by department : "+empservice.calculateAverageSalary(emp,"CS"));
	}

}
