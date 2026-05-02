package Abstruct;

public abstract class Page {
	
	public Page() {
		System.out.println("Page class default construtor");
	}
	
	public Page(int a ) {
		System.out.println("Page class default construtor" + a);
	}
	//method without having body
	public abstract void title();
	public abstract void header();
	
	// can we haeve non abstract method
	public void timeOut() {
		System.out.println("non abstract method for timeout " + 20);
	}
	
	public final void logo() {
		System.out.println("final method -logo");
	}
		
	public static void getUrl() {
		System.out.println("http://www.xyz.com");
	}
}
