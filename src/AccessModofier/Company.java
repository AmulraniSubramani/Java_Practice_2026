package AccessModofier;

public class Company {

	
	// adding comments for access modifier 
	public String  name;
	private int sharePrice;
	protected String hq;
	String address;
	public static void main(String[] args) {
		Company obj = new Company();
		obj.name="amulrani";
		obj.sharePrice= 150;
		obj.hq="chennai";
		obj.address="Hexaware";
		
		
	}

}
