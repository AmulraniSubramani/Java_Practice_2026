package Inheitance;

public class TestCar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BMW b= new BMW();
		b.stop();
		b.refuel();
		b.start();
		b.engine();
		
		
		//top casting - we can not take child class indiduval methods
		Car c= new BMW();
		c.start(); // overriden method
		c.stop(); // car class metho d
		c.refuel(); // car class method
		
		//top casting with grand parents -
		Vehicle v= new BMW();
		v.engine();  //v class indiduval method
		
		//down costing - paren object can be refered by child class ref variable 
		//BMW b1= (BMW) new Vehicle(); // no error during compile time, but it throws cast exception during runt time
		
		
		
	}	
	

}
