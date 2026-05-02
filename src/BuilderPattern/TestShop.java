package BuilderPattern;

public class TestShop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shopping shop= new Shopping();
		shop.login("Amulrani", "Amulrani@123")
			.doSearch("dell ")
				.addToCart("dell")
					.doPayment("4512 2287", 125)
						.checkOrder("Dell")
							.logOut();
		
		System.out.println("-------------");
		shop.login()
			.checkOrder("dell")
				.logOut();
		
		System.out.println("-------------");
		
		shop.login(4586721l, 145)
			.doSearch("Dress", "pink")
				.addToCart("Dress")	
						.logOut();
		System.out.println("-------------");
		shop.login()
			.doPayment("amul@okicici", 5478, 125)
				.checkOrder("dress")	
					.logOut();
		
//		//creating object of employee
//		System.out.println("---------------");
//		Employee  emp =new Employee();
//		String name =emp.getEmpInfo().getName();
//		System.out.println(name);
		
	}

}
