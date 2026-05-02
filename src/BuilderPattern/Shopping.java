package BuilderPattern;

public class Shopping {
	
	public Shopping login() {
		System.out.println("login with default");
		return this;
	}
	
	public Shopping login(String userName, String pwd) {
		System.out.println("login to app with " + userName + pwd);
		return this;
	}
	
	public Shopping login(long ph, int otp) {
		System.out.println("login to app with :" + ph + otp);
		return this;
	} 
	
	public Shopping doSearch(String productName) {
		System.out.println("do seach with :" + productName);
		return this;
	}
	public Shopping doSearch(String productName, String color) {
		System.out.println("do seach with :" + productName + color);
		return this;
	}
	public Shopping addToCart(String productName) {
		System.out.println("adding to cart :" + productName);
		return this;
	}
	
	public Shopping doPayment(String cc, int otp) {
		System.out.println("do payment with credit card :" + cc + otp );
		return this;
	}
	
	public Shopping doPayment(String upi, int otp, int code) {
		System.out.println("adding to cart :" + upi + otp +code );
		return this;
	}
	
	public Shopping checkOrder(String productName) {
		System.out.println( "product name" +productName +  "order id is 1456");
		return this;
	}
	
	public Shopping logOut() {
		System.out.println("logout from the application");
		return this;
	}
	
}
