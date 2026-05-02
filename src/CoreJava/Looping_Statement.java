package CoreJava;

public class Looping_Statement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// while loop
		 int a=0;
		while( a<=10) {
			System.out.println(a);
			a++;
		}
		
		
		//checking reminder
		int  b=1;
		
		while(b<=10) {
			if(b% 2==0) {
				System.out.println("the given :" + b  + "is even number");
				//break;
			}
			b++;
		}
		
		// boolean flag validation
		
		boolean flag;
		
		while(flag= true) {
			System.out.println("Hi welcome to boolan flag checking");
			break;
		}
		
		// for loop
		System.out.println("**************************");
		for( int i=0; i<=10; i++) {
			System.out.println(i);
		}
		
		// print ASCII values using for loop
		System.out.println("*********print a-z value ");
		for(char c='a'; c<='z'; c++) {
			System.out.println(c);
		}
		
		//printing ASCII values
		System.out.println("********ASCII value");
		
		for(char d='a'; d<'z'; d++) {
			System.out.println((int) + d);
		}
		// double data types using for loop
		System.out.println("double for loop");
		for(double e=1.1; e<=45.1; e++) {
			System.out.println(e);
		}
		
		// do while
		System.out.println("*********************do while loop");
		int i =0;
		do {
			System.out.println(i);
		i++;
		}
		while(i<10);
		
		// for loop inside the loop
		System.out.println("loop inside the loop *************");
	
		for (int p=0; p<5; p++) {
			for(int q=0; q<2; q++) {
				System.out.println(p + "" + q);
			}
		}
	}

}
