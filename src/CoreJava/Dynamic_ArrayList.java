package CoreJava;

import java.util.ArrayList;

public class Dynamic_ArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// it is a dynamic array which helps to increase or decrease the size in run time
		// its a default class which is aaialble in java
		// size is not fixed 
		
		// how to decalre a Arraylist
		// have to create a object for arraylist
		
		ArrayList arrayL= new ArrayList();
		arrayL.add(100); //index 0
		arrayL.add(200); //1
		arrayL.add(300);//2
		System.out.println(arrayL.size());
		for(int a=0; a<arrayL.size(); a++) {
			System.out.println(arrayL.get(a));
		}
		arrayL.add(400);//3
		arrayL.add(500);//4
		System.out.println(arrayL.size());
		arrayL.remove(3); // removing 400
		System.out.println(arrayL);
		
		/// Array String
		
		ArrayList<String> arrString= new ArrayList<String>();
		System.out.println("ArrayList string _______________________");
		arrString.add("Amulrani");
		arrString.add("Vedashri");
		arrString.add("SiithShri");
		arrString.add("Praveen Appa");
		arrString.add("Aulekha");
		System.out.println(arrString);
		//arrString.clear();// clear method used to clear the entire arraylist which we created
//		System.out.println("after clear the arraylist ");
//		System.out.println(arrString);
		
		System.out.println(arrString.isEmpty());// to know whether the arraylist is empty or not, it retuns boolean value
		arrString.get(2); // to get the value of specific index
		
		System.out.println("for each loop ********************");
		for(int a=0; a<arrString.size(); a++) {
			if(arrString.get(a).equalsIgnoreCase("amulrani")) {
				System.out.println(arrString.get(a));
				break;
			}
		}
		
		
		// Object Array - used to strore all data types values
		
		ArrayList<Object> arrObj= new ArrayList<Object>();
		arrObj.add("Anulekha");
		arrObj.add(2);
		arrObj.add("cranberries");
		arrObj.add("Sunbeam katpadi");
		arrObj.add(" 1st rank");
		System.out.println(arrObj);
		int c=0;
		for(Object e: arrObj) {
			System.out.println( c+ "---" +e);
			c++;
		}
		int c1=0;
		for (int j=0; j<arrObj.size(); j++) {
			
			System.out.println( c1 +" :"+  arrObj.get(j));
			c1++;
		}
		
		
		
		
		
		
		
	}

}
