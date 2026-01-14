package CoreJava;

public class School {
    
	private int id;
	private String location;
	private String board;
	
	
	public School(int id,String location,String board) {
		this.id=id;
		this.board=board;
		this.location=location;
	}
	public void display() {
		System.out.println(id+" "+location+" "+board);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        School sc=new School(5,"Kolkata","ICSE");
        sc.display();
	}

}
 class Book {
	
	private int id;
	private String author;
	private double price;
	
	
	public Book(int id,String author,double price) {
		this.id=id;
		this.author=author;
		this.price=price;
	}
	public void display() {
		System.out.println(id+" "+author+" "+price);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book sc=new Book(5,"Ruskin Bond",252);
		sc.display();
	}
	
}
 class Pen {
		
	private int id;
	private String colour;
	private double price;
	
	
	public Pen(int id,String colour,double price) {
		this.id=id;
		this.colour=colour;
		this.price=price;
	}
	public void display() {
		System.out.println(id+" "+colour+" "+price);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book sc=new Book(5,"Black",80);
		sc.display();
	}
	
}
 class PhoneBook {
		
	private int id;
	private long phone_number;
	private String name;
	
	
	public PhoneBook(int id,long phone_number,String name) {
		this.id=id;
		this.phone_number=phone_number;
		this.name=name;
	}
	public void display() {
		System.out.println(id+" "+phone_number+" "+name);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PhoneBook sc=new PhoneBook(5,25364125,"Raju Kumar");
		sc.display();
	}
	
}
 class TV {
		
	private int id;
	private String brand;
	private double price;
	
	
	public TV(int id,String brand,double price) {
		this.id=id;
		this.brand=brand;
		this.price=price;
	}
	public void display() {
		System.out.println(id+" "+brand+" "+price);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TV sc=new TV(5,"Samsung",25200);
		sc.display();
	}
	
}


