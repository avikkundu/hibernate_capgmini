package CoreJava;

public class Singleton {
	
	private static Singleton[] ob=new Singleton[5];
	private static int count=0;
	private Singleton() {}
	
	public static synchronized Singleton getInstance() {
		if(count<5)
		{
			ob[count]=new Singleton();	
			return ob[count++];
		}
		return null;
		
	}

}

 class Singleton2 {
	
	private static Singleton2 ob;
	
	private Singleton2() {}
	
	public static synchronized Singleton2 getInstance() {
		if(ob==null)
		{
			ob=new Singleton2();
		
		}
		return ob;
		
	}
	
}
