package ConstructorConcept;

import java.util.ArrayList;

public class TestUniversity {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//creating arraylist<string>
		ArrayList<String> VITUniversity_CourseList=new ArrayList<>();
		VITUniversity_CourseList.add("B.sc computer science");
		VITUniversity_CourseList.add("B.sc Maths");
		VITUniversity_CourseList.add("BE");
		VITUniversity_CourseList.add("ME");
		VITUniversity_CourseList.add("M.phil");
		University_Constructor obj= new University_Constructor("VIT", "Katpadi", VITUniversity_CourseList);
		System.out.println(obj.getname() + " :"+ obj.getHq() +" :" + obj.getList());
		
		
		
		//updating the courseList
		VITUniversity_CourseList.add("B.tech");
		VITUniversity_CourseList.add("BCA");
		
		obj.setCourseList(VITUniversity_CourseList);
		System.out.println(obj.getname() + " :"+ obj.getHq() +" :" + obj.getList());
		
		
	}

}
