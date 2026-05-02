package CoreJava;

public class MethodsInJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MethodsInJava obj= new MethodsInJava();
		obj.test();
		int aa= obj.sum();
		System.out.println(aa);
		String a= obj.getTrainerName();
		if(a.equalsIgnoreCase("amulrani")){
			System.out.println("Name matched");
		}
		else {
			System.out.println("Name  not matched");
		}
		
		int sumValue  =obj.add(40, 5);
		System.out.println(sumValue);
		
	}
	
	// 1. method- no input and no return
	
	public void test() {
		System.out.println("Hi welcome to test metod");
	}
	
	
	//2. no input but some return
	
	public int sum () {
		int a=5;
		int b=10;
		int result = a+b;
		return result;
		
	}
	
	//3. no input but return some string
	public String
	getTrainerName() {
		String name="Siitha papa";
		return name;
	}
	
	
	//4. some input and some return 
	
	public int add(int a , int b) {
		int sum = a+b;
		return sum;
	}
	
	

	

}
