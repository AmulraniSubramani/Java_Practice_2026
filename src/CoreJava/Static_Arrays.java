package CoreJava;

public class Static_Arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Array is used to store multiple values by index
		//1. Integer array
		
		int a[]= new int[5];
		a[0]=1;
		a[1]=5;
		a[2]=6;
		a[3]=7;
		a[4]=3;
		for(int i=0; i<=a.length-1;i++) {
			System.out.println(a[i]);
		}
		
		// arithemetic operation between index
		System.out.println("Addition");
		System.out.println(a[1] + a[4]);
		
		// student marlist
		int studentMark[]= new int[5];
		studentMark[0]= 95;
		studentMark[1]= 96;
		studentMark[2]= 97;
		studentMark[3]= 98;
		studentMark[4]= 95;
		
		for (int a1=0; a1<=studentMark.length-1;a1++) {
			System.out.println("Student Mark list : "+studentMark[a1]);
		}
		
		// String array
		
		String stuName[]= new String[5];
		stuName[0]="Anulkeha";
		stuName[1]="praveen";
		stuName[2]="Amulrani";
		stuName[3]="Vedashri";
		stuName[4]="11";
		int cnt=0;
		for(int j=0; j<=stuName.length-1; j++) {
			System.out.println(cnt+":" + stuName[j]);
			cnt++;
		}
		
		System.out.println("for each loop_____________");
		
		for(String ss: stuName) {
			System.out.println(ss);
		}
		
		// Object Array
		
		Object empDetails[]= new Object[5];
		empDetails[0]="Amulrani";
		empDetails[1]=38;
		empDetails[2]=true;
		empDetails[3]=1350000l;
		empDetails[4]="Chennai";
		
		for(Object obj: empDetails ) {
			System.out.println(obj);
		}
		
		//car information using object[]
		
		Object carInfo[]= new Object[4];
		carInfo[0]="BMW";
		carInfo[1]="black";
		carInfo[2]=4;
		carInfo[3]="Automatic";
		
		 int count=0;
		for(Object ob: carInfo) {
			System.out.println(count + " :" + ob);
			count++;
			
		}
				
				
				
	}

}
