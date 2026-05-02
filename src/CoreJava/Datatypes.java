package CoreJava;  


//in java all the keywords in small letter. its always end with ;
//package, public, static, void are keywords
public class Datatypes {

	public static void main(String[] args) {  // JVM - Java virtual machine, its responsibility to check the code line by line and execute, it checks the main method with String[] args
		
		// TODO Auto-generated method stub
		// what do you mean by data types  - A type of data
		// java is strict data types , without data type we can not declare anything
		// java is faster than pythan 
		 
				
		//data types
		//Strict types
		
		//1. primitive data types : we dont need to create objects to store the values
			//a. numeric type
				//char type:  char
				//Integral type; byte,short,int,long
				//Floating -point : float , double
			//b . boolean type : boolean - true /false
		
		//**********************************
		
		//1.byte
		//range -128  to 127
		//size - 1 byte- 8 bits
		
		byte a=10;
		byte b=30;
		System.out.println(a+b);
		
		//2. short
		//range :-32768 to 32767
		//size: 2 byte - 196 bits
		
		short s=2156;
		short ss = 457;
		System.out.println(s+ss);
		
		
		//3. integer
		//range: very high ( -2^32 to 2^31-1)
		// range :  -214783648 to 214783647
		//size: 4 bytes - 32 bits
		  int i= 200;
		  int j=2541;
		  System.out.println(i+j);
				
		  
		//4. long
		  //range:-2^63 to 2^63-1
		  // size: 4 bytes- 64 bits
		  // aadhar number, mobile number, population ,
		  // for long values  add l after it 
		  long l =  1245785122;
		  //long adhar = 54789654789l;  // it takes huge memory so comment it 
		  //System.out.println(adhar);
		  
		 //5. float
		  // size 4 bytes: 32 bits
		  //range:after .upto 7 decimal digits
		  
		  // two ways to declare float 1.) add f after the value 
		  // telling explicitily to write float
		  // we store integer value in float data type
		  
		  float f= 12.33f;
		  float ff= (float) 34.55;  // convert it as a float
		  
		  System.out.println(f);  // 12.33  - it will ignore f while printing
		  
		 //6. double
		  //size: 4 bytes- 32 bits
		  //range : after. up to 16 decimal digits
		  // we can do arthimetic operation 
		  double d1= 12.33;
		  double d2= 40.21;
		  System.out.println(d1+d2);
		  
		 //7. char: (unicode charcters)
		  // it is a single digit  value
		  //size: 2 bytes:16 bits
		  //range: ?---------------------------------
		  char c1='a';
		  char c2='1';
		  char c3= '$';
		  //unicode  chars: 
		  
		  //8.boolean - either it can be true/false
		  //size: appro: 1 bit
		  //range:true/false
		  
		  boolean flag=true;
		  boolean flag2= false;
		  boolean isActive=true;
		  boolean isUSCitizen=false;
		  
		  if(isActive) {
			  System.err.println("yes");
		  }
		  
		  
		  
	
		  
		  
		
		
		
		//2. non primitive data types: class, object,arrys , interface
		
		
		
		
		
	}

}
