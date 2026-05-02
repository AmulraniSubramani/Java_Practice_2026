package OOP_Encapsulation;

public class Company {

	private String name;
	private int empCount;
	private String hq;
	public String CEO;
	
	
	public String getComInfo() {
		String info=name +empCount + hq+ CEO;
		return info;
	}
	
	//*****************Another way 
	//varies way to create setter and getter
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	
	public void setEmpCount( int empCount) {
		this.empCount=empCount;
	}
	public int getEmpCount() {
		return empCount;
	}
	public void setHq(String hq) {
		this.hq = hq;
	}

	public String getHq() {
		return hq;
	}
	
	
//**************************not a good practice
	
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Company obj= new Company();
//		obj.name="Amulrani";
//		obj.empCount=150;
//		obj.hq="Chennai";
//		System.out.println(obj.name);
//		System.out.println(obj.empCount);
//		System.out.println(obj.hq);
//		
//	}

}
