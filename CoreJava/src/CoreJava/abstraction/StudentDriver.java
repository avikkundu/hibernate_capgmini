package CoreJava.abstraction;

import java.util.Scanner;

public class StudentDriver {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of students");
		int n=sc.nextInt();
		System.out.println("Enter passing marks");
		int pass=sc.nextInt();
		
		
		Student[] students=new Student[n];
		
		for(int i=0;i<n;i++) {
			System.out.println("Enter student id,name,marks");
			int id=sc.nextInt();
			String name=sc.next();
			int marks=sc.nextInt();
			students[i]=new Student(id,name,marks);
		}
		
		Student[] a=Student.getPassStudents(students,pass);
		
		for(Student t:a) {
			if(t!=null) {
			System.out.println("Name : "+t.name);
			System.out.println("Marks : "+t.marks);
			System.out.println("id : "+t.id);
			}
		}
		
	}

}
