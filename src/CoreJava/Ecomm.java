package CoreJava;

public class Ecomm {

	
	// method overloading happen with in the same class with different parameters
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Ecomm com = new Ecomm();
		com.login();
		com.login("Amulrani");
		com.login("amulrani", "amulrani@123");
		com.login(67983, "amulrani", "amulrani@123");

	}

	
	public void login() {
		System.out.println("Login ");
	}
	
	public String login( String name) {
		System.out.println("Login with Name: " + name);
		return name;
	}
	
	public void login(String name,String pwd) {
		System.out.println("login with name and pwd : " + name  + pwd);
	}
	public void login(int empID, String name,String pwd) {
		System.out.println("login with EMP ID, name and pwd :  " + empID + name + pwd);
	}
}
