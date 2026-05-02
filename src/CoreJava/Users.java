package CoreJava;

public class Users {

	
	// global variales
	
	String name;
	int age;
	String city;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// creating an object for class
		// when interchaning the the object reference, the object can have two reference.
		Users u= new Users();
		u.name="Amulrani";
		u.age=38;
		u.city="Vellore";
		
		// creating an 2nd object for class
		Users u1= new Users();
		u1.name= "Anulekha";
		u1.age=7;
		u1.city="US";
		
		//creting an 3rd object for class
		
		Users u2 = new Users();
		u2.name="varnike";
		u2.age=2;
		u2.city= "Katpadi";
		
		System.out.println( u.name  +" " +  +u.age + " " + u.city);
		System.out.println( u1.name  +" " +  +u1.age + " " + u1.city);
		System.out.println( u2.name  +" " +  +u2.age + " " + u2.city);
		
		u=u1;
		System.out.println( u.name  +" " +  +u.age + " " + u.city);
		System.out.println( u1.name  +" " +  +u1.age + " " + u1.city);
		System.out.println( u2.name  +" " +  +u2.age + " " + u2.city);
		u1=u2;
		
		System.out.println( u.name  +" " +  +u.age + " " + u.city);
		System.out.println( u1.name  +" " +  +u1.age + " " + u1.city);
		System.out.println( u2.name  +" " +  +u2.age + " " + u2.city);
		
		u2=u;
		
		System.out.println( u.name  +" " +  +u.age + " " + u.city);
		System.out.println( u1.name  +" " +  +u1.age + " " + u1.city);
		System.out.println( u2.name  +" " +  +u2.age + " " + u2.city);
				

	}

}
