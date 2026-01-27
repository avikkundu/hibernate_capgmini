package CoreJava.Exception;

public class Main {
    
	public static void checkId(String id) {
		if(id.equals("employee_id"))System.out.println("employee id found !!");
		else throw new IdNotExistException("Invalid id exception");
	}
	public static void checkName(String name){
		if(name.equalsIgnoreCase("MNC"))System.out.println("Valid MNC");
		else throw new InvalidNameException();
	}
	public static void main(String[] args) {
		 
		Integer y=10;
		int a=10;
		Integer b=a;
		    Integer k=Integer.valueOf("252");
		String id="employee_id";
		checkId(id);
		id="opopop";
		checkId(id);
		
		int age=100;
		if(age<0)throw new Age(age+" is invalid . ");
		else System.out.println("Age is valid");
		
			 age=-10;
			if(age<0)throw new Age(age+" is invalid . ");
			else System.out.println("Age is valid");
			
			age=100;
			if(age<0)throw new Age(age+" is invalid . ");
			else System.out.println("Age is valid");
			
			
		
	}
}
