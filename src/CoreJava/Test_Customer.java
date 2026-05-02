package CoreJava;

public class Test_Customer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//create the object of the customer 
		Customers cus= new Customers();
		cus.name="Amulrani";
		cus.emailID="Amulsubramani@gamil.com";
		cus.phoneN=8939842693l;
		
		cus.prime=true;
		System.out.println(cus.name);
		System.out.println(cus.emailID);
		System.out.println(Customers.category);
		
		int anuSsalary=100;
		final int days=7;  // final keywords is used for constand variables
		int toalAmount=days* anuSsalary;
		System.out.println(toalAmount);
		
		
	
		
	}

}
