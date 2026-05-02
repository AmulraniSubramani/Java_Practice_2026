package Abstruct;

public class LoginPage extends Page {

	public LoginPage() {
		System.out.println("login page  constructor ");
	}

	@Override
	public void title() {
		System.out.println("title");
		
	}

	@Override
	public void header() {
		System.out.println("header");
		
	}
	
	public void  doLogin() {
		System.out.println("Do login");
	}

	@Override
	public void timeOut() {
		System.out.println("non abstract method" + 5);
	}
}
