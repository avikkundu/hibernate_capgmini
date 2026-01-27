package CoreJava.abstraction;

public class BankDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Bank ob=new SBI();
		ob.getInterestRate();
		Bank ob2=new HDFC();
		ob2.getInterestRate();

	}

}
