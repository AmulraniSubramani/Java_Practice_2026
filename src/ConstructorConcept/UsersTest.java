package ConstructorConcept;

public class UsersTest {

	public static void main(String[] args) {
		
		Users u= new Users("Amulrani", 38);
		System.out.println(u.getName());
		System.out.println(u.getAge());
		
		u.setName("vedahshri");
		System.out.println(u.getName());
		
		
	}

}
