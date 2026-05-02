package OOP_Encapsulation;

public class Employee {

	private String empName;
	private boolean isActive;
	private int salary;
	private long phone;
	private char gender;
	
	
	public void getEmpInfo(String empname, boolean active, int salary, long ph, char eGender) {
		System.out.println("Employee details :" + empname+ active+ salary+ph +eGender);
		
		
	}


	public String getEmpName() {
		return empName;
	}


	public void setEmpName(String empName) {
		this.empName = empName;
	}


	public boolean isActive() {
		return isActive;
	}


	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}


	public int getSalary() {
		return salary;
	}


	public void setSalary(int salary) {
		this.salary = salary;
	}


	public long getPhone() {
		return phone;
	}


	public void setPhone(long phone) {
		this.phone = phone;
	}


	public char getGender() {
		return gender;
	}


	public void setGender(char gender) {
		this.gender = gender;
	}
}
