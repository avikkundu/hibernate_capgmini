package CoreJava.inheritance;

public class Student extends Human{
	
	double percentage;
	
	Student(String name,int age,char gender,double percentage){
		super(name,age,gender);
		this.percentage=percentage;
	}

}
