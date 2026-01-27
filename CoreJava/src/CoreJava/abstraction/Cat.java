package CoreJava.abstraction;

public class Cat implements Animal{

	@Override
	public void sound() {
		System.out.println("Cat");
		
	}

	@Override
	public void color() {
		System.out.println("Brown");
		
	}
	public static void main(String[] args) {
		Animal ob=new Cat();
		ob.color();ob.sound();
		Animal ob2=new Dog();
		ob2.color();ob2
		.sound();
	}

}
