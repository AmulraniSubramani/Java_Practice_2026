package OOP_Encapsulation;

public class LoginPageTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

			//1st user
			LoginPage obj= new LoginPage();
			obj.setUserName("amulrani@gmail.com");
			obj.setPassword("Amlrani@123");
			
//			System.out.println(obj.getUserName());
//			System.out.println(obj.getPassword());
			
			
			obj.doLogin(obj.getUserName(), obj.getPassword());
			
			//2nd user
			
			LoginPage lp2=new LoginPage();
			lp2.setUserName("Anulekha@gmail.com");
			lp2.setPassword("Anulekha@123");
			
			obj.doLogin(lp2.getUserName(), lp2.getPassword());
			
			//updating username for 1st user
			obj.setUserName("vedahshri@gmail.com");
			obj.doLogin(obj.getUserName(), obj.getPassword());
			
	}

}
