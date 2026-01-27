package CoreJava.abstraction;

public class Student {
	
	int id;
	String name;
	int marks;
	
	public Student(int id,String name,int marks) {
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
	
	///pass student filter 35;
	
	public static Student[] getPassStudents(Student[] students,int pass) {
		
		Student[] ans=new Student[students.length];
		int index=0;
		for(Student std:students)
		{
			if(std.marks>=pass) {
				ans[index++]=std;
			}
		}
		
//		for(int i=index;i<ans.length;i++)
//		{
//			ans[i]=null;
//		}
		
		return ans;
	}

}
