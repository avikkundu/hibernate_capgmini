package CoreJava.inheritance;

public class Student2 extends Person{
	
	private int rollNumber;
	private String grade;
	private Course course;
	public Course getCourse() {
		return course;
	}
	public void setCourse(Course course) {
		this.course = course;
	}
	public int getRollNumber() {
		return rollNumber;
	}
	public void setRollNumber(int rollNumber) {
		this.rollNumber = rollNumber;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	public Student2(String name, int age, int rollNumber, String grade) {
		super(name, age);
		this.rollNumber = rollNumber;
		this.grade = grade;
	}
	
	

}
