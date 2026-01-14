package CoreJava;

import java.util.Scanner;

public class College {

	private String name;
	private String location;
	
	public void exam() {
		System.out.println("Exam going on in "+name+" at "+location);
	}
	public void printCollege() {
		System.out.println("College name is "+name);
	}
	public void initialize() {
		this.name="NIT";
		this.location="Durgapur";
	}
	public static void main(String[] args) {
	
		College ob=new College();

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of objects");
		int n=sc.nextInt();
		sc.nextLine();
		for(int i=1;i<=n;i++) {
			System.out.println("Enter college name");
			
			String nm=sc.nextLine();
			
			System.out.println("Enter college location");
			String loc=sc.nextLine();
			
			ob.name=nm;ob.location=loc;
			ob.exam();
		}
		
		ob.initialize();ob.exam();
;	}

}
