package Abstruct;

public class TestPage {

	public static void main(String[] args) {
		LoginPage obj= new LoginPage();
		obj.title();
		obj.header(); 
		obj.timeOut(); // 5 sec
		obj.logo();  // final method from page (parent abstract) 
		Page.getUrl();
		
		//top casting  - we can not access child class indidual methods
		Page p=new LoginPage();
		p.title();
		p.header();
		p.timeOut(); //20 sec
		
		//down casting is not allowed
		//new Page(); 
		

	}

}
