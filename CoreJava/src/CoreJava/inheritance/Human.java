package CoreJava.inheritance;

public class Human {
	
	String name;
	int age;
	char gender;
	
	public Human(String name,int age,char gender) {
		this.name=name;
		this.age=age;
		this.gender=gender;
	}
	public Human() {
		this.name=null;
		this.age=0;
		this.gender='\u0000';
	}

}
