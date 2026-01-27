package CoreJava.abstraction;

public class JuniorDeva extends Deva{
	
	@Override
	public void goldLoan() {
		System.out.println("Junior Deva paid gold loan");
	}
	
	public void bike() {
		System.out.println("Riding bike");
	}
	public static void main(String[] args) {
		JuniorDeva ob=new JuniorDeva();
		ob.goldLoan();
		ob.homeLoan();
		ob.bike();
		
		Parent p=new JuniorDeva();
		p.homeLoan();p.goldLoan();
		Deva dev=new JuniorDeva();
		dev.homeLoan();dev.goldLoan();
		
	}

}
