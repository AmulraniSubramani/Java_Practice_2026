package ConstructorConcept;

import java.util.ArrayList;

public class University_Constructor {

	private String name; 
	private String  hq;
	private ArrayList<String> courseList = new ArrayList<>();
	
	public University_Constructor(String name,String hq,ArrayList<String> courseList) {
		this.name=name;
		this.hq=hq;
		this.courseList=courseList;
		
	}
	
	public String getname() {
		return name;
		
	}
	public String getHq() {
		return hq;
	}
	public ArrayList<String> getList(){
		return courseList;
	}
	
	public void setCourseList(ArrayList<String> courseList) {
		this.courseList=courseList;
	}
}
