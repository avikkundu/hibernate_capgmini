package CoreJava.Collection;

import java.util.ArrayList;
import java.util.List;

class Student {
	
	int id;
	String name;
	int marks;
	
	public Student(int id,String name,int marks) {
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
	
	public String toString() {
		return "id : "+id+" name : "+name+" marks: "+marks;
	}

}
public class StudentDriver2{
	List<Student> students;
	
	public void display() {
		for(Student s:students) {
			System.out.print(s);
		}
		System.out.println();
	}
	
	public List<Student> getPassedStudents(int pass){
		List<Student> res=new ArrayList<>();
		
		for(Student s:students) {
			if(s.marks>=pass)res.add(s);
		}
		
		return res;
	}
	
	public void displayTopper() {
		Student ans=students.get(0);
		
		for(Student s:students) {
			if(ans.marks<=s.marks)ans=s;
		}
		
		System.out.println("Topper student : "+ans);
	}
	
	public Student searchStudentByName(String name) {
		
		for(Student s:students) {
			if(s.name.equals(name))return s;
		}
		return null;
	}
	
	public void countStudents(int pass) {
		int p=0,f=0;
		
		for(Student s:students) {
			if(s.marks>=pass)p++;
			else f++;
		}
		
		System.out.println("Pass Students : "+p);
		System.out.println("Failed Students : "+f);
	}
	
}