package OOP_Encapsulation;

public class Test_Com {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Company obj= new Company();
		obj.setName("Hexaware");
		obj.setEmpCount(150);
		obj.setHq("chennai");
		obj.CEO="Anulekha Praveen";
		System.out.println(obj.getName());
		System.out.println(obj.getEmpCount());
		System.out.println(obj.getHq());
		
		String inf= obj.getComInfo();
		System.out.println(inf);
	}

}
