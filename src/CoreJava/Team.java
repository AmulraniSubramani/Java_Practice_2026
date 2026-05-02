package CoreJava;

import java.util.ArrayList;

public class Team {

	// WAF - write a function - pass the team name
	// return the list of device - ArrayList<String>

	public ArrayList<String> getDeviceList(String teamName) {
		ArrayList<String> arrDeviceList = new ArrayList<String>();

		if (teamName.equalsIgnoreCase("QA")) {
			arrDeviceList.add("iphone x");
			arrDeviceList.add("iphone 7");
			arrDeviceList.add("samsung");
			arrDeviceList.add("i-pad");

		} else if (teamName.equalsIgnoreCase("dev")) {
			arrDeviceList.add("mac book");
		}

		else {
			System.out.println("team not found");
		}
		return arrDeviceList;
	}
	
	//WAF - input :browser name(String)
	//return - void

	public void launchBrowser(String browserName) {
		switch (browserName.toLowerCase()) {
		case "chrome":
			System.out.println("launch browser :" + browserName);
			break;
		case "firefox":
			System.out.println("launch browser : " + browserName);
			break;
		case "safari":
			System.out.println("launch browser: " + browserName);
		default:
			System.out.println("pass righr browser :" + browserName);
			break;
		}
	}
	
	//WAF - input-StudentName(String)
	// return Object[]
	
	public Object[] getStudentInfo(String studentName) {
		Object ObjStudent[]= new Object[3];
		
		if(studentName.equalsIgnoreCase("Anu")) {
			ObjStudent[0]="Anulekha";
			ObjStudent[1]=8;
			ObjStudent[2]="cranberries";
		}
		else if(studentName.equalsIgnoreCase("veda")) {
			ObjStudent[0]="Vedashri";
			ObjStudent[1]=1.5;
			ObjStudent[2]="pre kg";
		}
		else if(studentName.equalsIgnoreCase("praveen")) {
			ObjStudent[0]="PM";
			ObjStudent[0]=12;
			ObjStudent[0]="Manager";
		}
		return ObjStudent;
		
	}
	
	
	
	
	
//	public void launchBrowser(String browserName) {
//		switch (browserName.toLowerCase()) {
//		case "chrome":
//			System.out.println("launch chrome browser:" + browserName);
//			break;
//		case "firefox":
//		System.out.println("launch firefox:" + browserName);
//			break;
//		case "safari":
//			System.out.println("launch safari");
//			break;
//		default:
//			System.out.println("pass corrct browser bname : " + browserName);
//			break;
//		}
//	}
//	
//	//WAF - input param: studentName(String)
//	//return : static array: Object Array
//	
//	public Object[] getStudentInfo(String studentName) {
//		System.out.println("Student Name : " + studentName);
//		Object info[] = new Object[3];		
//		
//		if(studentName.equals( "Anulekha")) {
//			info[0]="Anulekha Siitha";
//			info[1]="7";
//			info[2]="Cranberries";
//		}
//		else if(studentName.equals("veda")) {
//			info[0]= "Varanika";
//			info[1]="1.5'";
//			info[2]="prekg";
//		}
//		else {
//			System.out.println("student name is not available");
//		}
//		return info;
//	}

}
