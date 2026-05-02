package CoreJava;

import java.util.ArrayList;
import java.util.Arrays;



public class TestNameDevice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// creating object

		Team t = new Team();
		ArrayList<String> arrDevL = t.getDeviceList("qa");
		System.out.println(arrDevL);
		if (arrDevL.size() == 3) {
			System.out.println("PAss");
		} else {
			System.out.println("fail");
		}

		// launch browser

		t.launchBrowser("firefox");
		Object[] obj = t.getStudentInfo("amuq");
		System.out.println(Arrays.toString(obj));
		
		for(Object e: obj) {
			System.out.println(e);
		}
	}

}
