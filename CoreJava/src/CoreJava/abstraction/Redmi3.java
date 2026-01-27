package CoreJava.abstraction;

public class Redmi3 extends Redmi2{
	
	@Override
	public void smartCamera() {
		System.out.println("Smart Camera in Redmi3");
	}

	public static void main(String[] args) {
		
		Redmi3 ob=new Redmi3();
		ob.battery();ob.camera();ob.smartCamera();
		Redmi2 ob2=(Redmi2)ob;
		
		ob2.battery();ob2.camera();
		
		Redmi1 ob3=(Redmi1)ob2;
		
		ob3.battery();ob3.camera();
	}

}
