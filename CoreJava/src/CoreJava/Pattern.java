package CoreJava;

public class Pattern {

	public static void pat1(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n-i;j++)
			System.out.print(" ");
			for(int j=1;j<=i;j++)System.out.print("*");
			System.out.println();
		}
	}
	public static void pat4(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n-i;j++)
				System.out.print("*");
			
			System.out.println();
		}
	}
	public static void pat2(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++)System.out.print(" ");
			for(int j=1;j<=n-i;j++)
				System.out.print("*");
			
			System.out.println();
		}
	}
	public static void pat3(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++)
				System.out.print("*");
			
			System.out.println();
		}
	}
	public static void main(String[] args) {
		
		pat1(5);pat2(5);
		
		pat3(5);pat4(5);

	}

}
