package CoreJava;

class Fruit{
	String color;
	String name;
	
	Fruit(String color,String name){
		this.color=color;
		this.name=name;
	}
	Fruit(){
		this.color="";
		this.name="";
	}
	
}
public class Apple extends Fruit{
 
	int price;
	Apple(String color,String name,int price){
		this.color=color;
		this.name=name;
		this.price=price;
	}
	public static void main(String[] args) {
      
		Apple apple=new Apple("red","Kashmiri",100);
		System.out.println(apple.color);
		System.out.println(apple.name);
		System.out.println(apple.price);

	}

}
