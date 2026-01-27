package CoreJava.abstraction;

public class Football extends Game{
	
	@Override
	void start() {
		System.out.println("Starting Football Game");
	}
	@Override
	void end() {
		System.out.println("Ending Football Game");
	}
	
	public void play() {
		Football ob=new Football();
		ob.start();
		ob.end();
	}

}
