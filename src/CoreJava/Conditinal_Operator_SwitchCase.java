package CoreJava;

public class Conditinal_Operator_SwitchCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// == operator is use to compare the two primitive data types
		int a=10;
		int b=30;
		
		System.out.println(a==b); // if the conditin is true , it gives true otherwise gives false
		
		if(a==b) {
			System.out.println("both are same number");
		}
		else {
			System.out.println("not a same number");
		}
		
		
		// .equals() to used to compate two strings
		// launch the browser
		
		String browser="edge";
		if(browser.equalsIgnoreCase("chrome")) {
			System.out.println("chrome browser is launched");
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			System.out.println("firefox browser is launched");
		}
		else if(browser.equalsIgnoreCase("Edge")){
			System.out.println("edge browser is launched");
		}
		else if(browser.equalsIgnoreCase("Safari")) {
			System.out.println("safari browser is launched");
		}
		else {
			System.out.println("please provide correct browser");
		}
				
		// switch case 
		
		System.out.println("-----------------------------");
		String browserName="IE";
		switch (browserName.toUpperCase()) {
		case "chrome":
			System.out.println("chrome browser is launched");
			break;
		case "firefox":
			System.out.println("firefox browser is launched");
			break;
		case "edge":
			System.out.println("Edge browser is launched");
			break;
		default:
			System.out.println("please provide valid browsername");
			break;
		}
		
		// short circuit operator
		int x=10;
		int y=30;
		int z =50;
				if(x>y && x>z) {
					System.out.println("x is highest number");
				}
				else if(y>z) {
					System.out.println("y is highest number");
				}
				else {
					System.out.println("z is highest number");
				}
		
	}

}
