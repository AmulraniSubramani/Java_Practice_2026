package OOP_Encapsulation;

public class EmpTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp=new Employee();
		emp.setEmpName("Anulekha");
		emp.setSalary(25);
		emp.setPhone(4785269871l);
		emp.setActive(true);
		emp.setGender('f');
		
		emp.getEmpInfo(emp.getEmpName(),emp.isActive(),emp.getSalary(),emp.getPhone(),emp.getGender());
		
		Employee emp2= new Employee();
		emp2.setEmpName("Vedashsri");
		emp2.setActive(true);
		emp2.setSalary(85);
		emp2.setPhone(879695423l);
		emp2.setGender('f');
		
		emp2.getEmpInfo(emp2.getEmpName(),emp2.isActive(),emp2.getSalary(),emp2.getPhone(),emp2.getGender());
		
		
		
	}

}
