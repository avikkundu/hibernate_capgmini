package CoreJava.polymorphism;

public class MapV3 extends MapV2{
	
	public void bookCab() {
		System.out.println("booking a cab");
	}
	public static void main(String[] args) {
		MapV1 ob=new MapV1();
		MapV2 ob2=new MapV2();
		MapV3 ob3=new MapV3();
		
		ob.route();
		ob2.route();
		ob3.bookCab();
		
		((MapV2)ob3).route();
	    ((MapV1)ob3).route();
	    
	    int[] a=new int[5];
	    int o[]=new int[5];
		
	}

}
