package CoreJava;

public class BankAccount {
    
	private int id;
	private double balance;
	private int password;
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getBalance() {
		return balance;
	}

	public double setBalance(double balance) {
		if(balance<0) {
			System.out.println("Invalid balance");
			return -1;
		}
		this.balance = balance;
		return balance;
	}

	public int getPassword() {
		return password;
	}

	public void setPassword(int password) {
		this.password = password;
	}

	public static void main(String[] args) {
		
		

	}

}
