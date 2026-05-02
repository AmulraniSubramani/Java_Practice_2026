package CoreJava;

public class String_Concat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// String concatenation
		
		int a=10;
		int b=20;
		System.out.println("a+b");
		System.out.println("a-b");
		
		//String is class- always starts with Capital S, 
		// String is collection of multiple character
		
		String s= "testing";
		String s1 = "Selenium";
		System.out.println(s+s1);
		System.out.println(a+b+s+s1); 
		System.out.println(s+s1+a+b);
		System.out.println(s+s1+(a+b));
		
		char c='a';
		char c1='b';
		System.out.println(c+c1); // it return ASCII values, when we perform arthimatic operation
		System.out.println(c);
		System.out.println(Integer.toString(a)); // convert it as a string
		System.out.println((int) + c);// getting ASCII values without concatenation
		System.out.println((int)+ c1); // convert it to integer
		
		// ASCII values apply only fo char datatypes
		
		System.out.println(10/2);  // 5
		System.out.println(10/3);//3  - both numbers are integer
		System.out.println(10.0/3);  // 3.3
		System.out.println(0/1); // 
		//System.out.println(9/0);// 0  - Arithmetic exception
		//System.out.println(0/0);  // Arithmetic exception
		System.out.println(0.0/0);//NAN
		// to find the reminder
		int i=10;
		
		if(i%2==0) {
			System.out.println("Even number");
		}
		else {
			System.out.println("Odd number");
		}
		
		
		
	}

}
