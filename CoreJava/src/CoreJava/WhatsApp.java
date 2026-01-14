package CoreJava;

class App{
	String version;
	String type;
}
public class WhatsApp extends App{
	
	long phone_number;

	WhatsApp(String version,String type,long phone_number){
		this.version=version;
		this.type=type;
		this.phone_number=phone_number;
	}
	public void display() {
		System.out.println("Version : "+version);
		System.out.println("Type : "+type);
		System.out.println("Phone_number : "+phone_number);
	}
	public static void main(String[] args) {
		
		WhatsApp ob=new WhatsApp("0.1.2","text",1236547);
		ob.display();

	}

}
