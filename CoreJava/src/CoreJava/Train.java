package CoreJava;
import java.util.*;

public class Train {

	private int id;
	private String name;
	private long password;
	
	public void setId(int id) {
		this.id=id;
	}
	public void setName(String name) {
		this.name=name;
	}
	public void setPassword(long password) {
		this.password=password;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public long getPassword() {
		return password;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BankAccount acc=new BankAccount();
		acc.setId(5);
		acc.setBalance(50000);
	    acc.setPassword(123);
	    
		BankAccount customer=new BankAccount();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter customer id");
        customer.setId(sc.nextInt());
        System.out.println("Enter password");
        customer.setPassword(sc.nextInt());
        
        if(customer.getId()==acc.getId() && customer.getPassword()==acc.getPassword())
        {
        	System.out.println("Balance :: "+acc.getBalance());
        } 
        
//		Train trainer=new Train();
//		trainer.setId(1);
//		trainer.setName("Test");
//		trainer.setId(12345678);
//		System.out.println(trainer.getId()+" "+trainer.getName()+" "+trainer.getPassword());

	}

}
