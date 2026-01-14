package CoreJava;

public class January13 {

	static int a = 10;
	{
		System.out.println("non static block");
	}
	public static void main(String[] args) {

//		maxVal(1.2, 2.3, 4.5, 5.8, 0.5, 12.5, 1.1);
//		concat("a", "C");
//		concat("A", "B", "C");
        January13 ob=new January13();
		
	}

	public static void add(String s, int... add) {

	}

	public static void concat(String... s) {
		String res = "";
		for (String str : s)
			res += str;
		System.out.println("New string : " + res);

	}

	public static void e2() {
		int a = 2;
		System.out.println(January13.a);

	}

	public static void e3() {

		System.out.println(January13.a);

	}

	public static void maxVal(double... ds) {
		double m = 0;
		for (double d : ds)
			m = Math.max(d, m);
		System.out.println("Max value : " + m);

	}

}
