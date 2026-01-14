package CoreJava;

class Animal{
	String name;
	String color;
	int num_of_legs;
	
	public void printAnimal() {
		System.out.println("Animal name "+name);
		System.out.println("Animal Colour "+color);
		System.out.println("Number of legs "+num_of_legs);
	}
}
public class Dog extends Animal{

	Dog(String name,String color,int num_of_legs){
		this.name=name;
		this.num_of_legs=num_of_legs;
		this.color=color;
	}
	public static void main(String[] args) {
		
		Dog dog=new Dog("Lab","golden",4);
		dog.printAnimal();

	}

}
