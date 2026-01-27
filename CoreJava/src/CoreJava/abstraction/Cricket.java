package CoreJava.abstraction;

public class Cricket extends Game{
	
	@Override
	void start() {
		System.out.println("Starting Cricket Game");
	}
	@Override
	void end() {
		System.out.println("Ending Cricket Game");
	}
	
	public void play() {
		Cricket ob=new Cricket();
		ob.start();
		ob.end();
	}

}
