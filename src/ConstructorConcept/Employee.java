package ConstructorConcept;

public class Employee {

	// constuctor ... is having same name as class name
	// constructor does not have any return type & it does not return anything
	// its not a function
	// but function may or may not return
	// constructor can be overloaded (with paramater)
	// constructor will be called when you create an object of the class
	
	public Employee() { // default constructor
		System.out.println("Default constructor");
	}
	
	public Employee( int a) { // single params constructor

		System.out.println(" single arguments constructor  ;" + a);
	}
	public Employee(int a, String  b) { // duble params constructor
		System.out.println("double parameters constructor  :" + (a + b));
	}
	
	public static void main(String[] args) {
		Employee e1= new Employee(10,"constructo"); // dafault constructor will call by default
		Employee e2= new Employee(10);
		
	}
}
