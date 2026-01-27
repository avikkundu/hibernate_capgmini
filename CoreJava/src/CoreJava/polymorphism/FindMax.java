package CoreJava.polymorphism;

public class FindMax {
    
	public int maxi(int a,int b) {
		return a>b?a:b;
	}
	public int maxi(int a,int b,int c) {
		return a>b && a>c?a:(b>c)?b:c;
	}
	public float maxi(int a,float b) {
		return (a>b)?a:b;
	}
	public double maxi(double a,double b)
	{
		return (a>b)?a:b;
	}
	
	public static void main(String[] args) {
		FindMax ob=new FindMax();
		System.out.println("Max :: "+ob.maxi(5, 10));
		System.out.println("Max :: "+ob.maxi(5, 10,25));
		System.out.println("Max :: "+ob.maxi(5, 10.5f));
		System.out.println("Max :: "+ob.maxi(5.36, 0.10));

	}

}
