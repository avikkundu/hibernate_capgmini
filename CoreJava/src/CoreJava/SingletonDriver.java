package CoreJava;

public class SingletonDriver {

	public static void main(String[] args) {
		Singleton ob=Singleton.getInstance();
		System.out.println(ob);
	    ob=Singleton.getInstance();
		System.out.println(ob);
		ob=Singleton.getInstance();
		System.out.println(ob);
		
		ob=Singleton.getInstance();
		System.out.println(ob);
		
		ob=Singleton.getInstance();
		System.out.println(ob);
		
		ob=Singleton.getInstance();
		System.out.println(ob);
		ob=Singleton.getInstance();
		System.out.println(ob);
		

	}

}



