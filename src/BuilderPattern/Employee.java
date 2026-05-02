package BuilderPattern;

public class Employee {

	public Employee getEmpInfo() {
		System.out.println("get emp information");
		//return new Employee();   // not good practice
		return this;
	}

	public String getName() {

		return "admin name";
	}

}
