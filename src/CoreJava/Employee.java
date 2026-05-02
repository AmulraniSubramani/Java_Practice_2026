package CoreJava;

public class Employee {

	
	// class is a blueprint/ template fo all the object
	//class is a concept not a physical entity
	// to access a class object - we need to create an object
	
	//global variable or class varibale
	// either it can be static or non static variable
	
	//class variable will be common of the all the objects, but their values will be different
	
	String name;
	int age;
	double salary;
	boolean isActive;
	
	// default values only application for class variable
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee e= new Employee();
		
		
		
		e.name="amulrani";
		e.age=38;
		e.salary=13.5;
		e.isActive=true;
		
		System.out.println(e.name);
		System.out.println(e.age);
		System.out.println(e.salary);
		System.out.println(e.isActive);
		
		Employee e1= new Employee();
		e1.name="Anulekha";
		e1.age=7;
		e1.salary=85.45;
		e1.isActive=true;
		
		System.out.println(e1.name);
		System.out.println(e1.age);
		System.out.println(e1.salary);
		System.out.println(e1.isActive);
			
	}

}
