package ExceptionHandling;

public class TryCatchBlock {

	String nam="Selenium";


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=10;
		int b=2;
		
		System.out.println("a");
		System.out.println("a");
		System.out.println("a");
		
		try {
			int i=a/b;
			System.out.println(i);
			TryCatchBlock obj=null;
			System.out.println(obj.nam);
		}catch(ArithmeticException e) {
			System.out.println("arthmetic exception is coming");
			e.printStackTrace();
			
		} 
		catch(NullPointerException e) {
			System.out.println("arthmetic exception is coming");
			e.printStackTrace();
			
		} 
		finally {
			System.out.println("finally block executed");
		}
		
		
		System.out.println("B");
		System.out.println("B");
		System.out.println("B");
		
	}

}
