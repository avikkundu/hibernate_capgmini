package CoreJava.inheritance;

public class StudentCourse {
    
	
	public void showStudentCourseDetails(Student2 std) {
		
		System.out.println("Student name : "+std.getName()+"\n Age : "+std.getAge()+"\n grade : "+std.getGrade()+" \n roll number : "
		 +std.getRollNumber()+"\n Course id : "+std.getCourse().getCourseId()+"\n Course name : "+std.getCourse().getCourseName());
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub 
        
		Course cs=new Course(123,"CS");
		Student2 std=new Student2("Test",15,25,"AA");
		std.setCourse(cs);
		
		StudentCourse stdcourse=new StudentCourse();
		stdcourse.showStudentCourseDetails(std);
		
	}

}
