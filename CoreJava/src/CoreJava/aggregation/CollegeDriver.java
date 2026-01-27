package CoreJava.aggregation;

public class CollegeDriver {
	

	public static void main(String[] args) {
		Student student=new Student(45632,"Testing");
		Trainer trainer=new Trainer("Trainer","CS",student);
		College college=new College("IEM","Salt Lake",student,trainer);
		
		
		System.out.println("College :"+college);System.out.println("Student : "+student);
		System.out.println("Trainer : "+trainer);
		
	}

}
