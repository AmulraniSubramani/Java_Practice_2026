package CoreJava;

public class Static_Methods {

	
	public static void sendmail() {
		System.out.println("Static send mail");
	}
	
	public void getmail() {
		System.out.println("non static get mail");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// creating object
		Static_Methods sm= new Static_Methods();
		//calling non static methods
		sm.getmail();
		//calling static mehtods using class name
		Static_Methods.sendmail();
		
		//calling by using object reference name -- not a good practice
		sm.sendmail();
		
	}

}
