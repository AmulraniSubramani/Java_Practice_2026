package FinalizeConcept;

public class Employee {

	
	public void finalize() {
		System.out.println("emp --- finalize method");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp= new Employee();
		emp=null;
		
		System.out.println("emp main method");
		System.gc();
		System.out.println("end of the main method");
	}

}
