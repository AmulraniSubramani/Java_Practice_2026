package ConstructorConcept;

public class Users {
	private String name;
	private int age;
	private  String city;
	
	//constructor is helping to set the class variables //like setter
	// we can omit setter methods
	//if we have constructor, no need to add seeter,its optional
	//we need getter methods
	//to update the value, we need setter
	public  Users(String name, int age) {
		this.name= name;
		this.age = age;

	}

	//constructor is helping to set the class variables //like setter
	public Users(String name,int age , String  city) {
		this.name=name;
		this.age=age;
		this.city=city;
	}
	public String getName() {
		return name;
		
	}
	
	public int getAge(){
		return age;
	}
	public String getCity() {
		return city;
	}
	
	
	public void setName(String name) {
		this.name=name;
	}
}
