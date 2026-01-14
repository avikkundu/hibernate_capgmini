package CoreJava;

public class Greatest3 {

	public static void greatestNumber(int a,int b,int c) {
		System.out.println((a>b && a>c)?a:(b>c)?b:c);
	}
	public static void smallestNumber(int a,int b,int c) {
		System.out.println((a<b && a<c)?a:(b<c)?b:c);
	}
	public static void main(String[] args) {
		
		greatestNumber(10,50,100);
		smallestNumber(10,50,100);

	}

}
