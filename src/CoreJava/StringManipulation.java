package CoreJava;

public class StringManipulation {

	public static void main(String[] args) {
		
		//string is collection of multiple character , it always maintain charater array internally
		//lowest index 0
		// length() is used to calculate the length
		String str= "This is my java code and i am so happy with java i love java";
		int len= str.length();
		System.out.println(len);
		System.out.println("lowerst index : " + 0 + "   highest index :" + (len-1));
		
		//charAt - return charcter
		System.out.println(str.charAt(3));
		//System.out.println(str.charAt(-1));  // no -1 index concept  -stringindexoutof exception
		
		System.out.println(str.charAt(37));
		
		//index of - return the index
		System.out.println(str.indexOf("h"));
		System.out.println(str.indexOf('T'));
		
		//to get second occurance
		System.out.println(str.indexOf('i')); // 1st occurance
		//System.out.println(str.indexOf('i', 3)); // 2nd occurance with hardcode
		System.out.println(str.indexOf('i' , str.indexOf('i') +1));
		
		System.out.println(str.indexOf("java")); // it retrun first position of j
		System.out.println(str.indexOf("java" , str.indexOf("java") +2));
		
		
		String userName ="Welcome admin";
		
		if(userName.indexOf("admin") == 8) {
			System.out.println("pass");
		}
		else {
			System.out.println("fail");
		}
		
		//contains - return boolean value
		String strr=" i like to study java";
		System.out.println(strr.contains("selenium"));
		
		//string comparison
		String s1= "welcome admin";
		String s2= "Welcome admin";
		System.out.println(s1.equals(s2)); // equals used to compare the value , if its matches it returns true
		
		System.out.println(s1.equalsIgnoreCase(s2));
		
		//trim - before and after
		String tr= "     hello world";
		System.out.println(tr.trim());
		
		// remove white spaces 
		String stt= " hello world testing    ";
		System.out.println(stt.replaceAll("\\s+", "A"));  // s+ 
		
		
		String d= "10-06-1985";
		System.out.println(d.replaceAll("-", "/"));

		String c= "cranberries";
		System.out.println(c.replaceAll("cran", "blue"));
		
		String veg= "carrot, apple ,mango, orange";
		System.out.println(veg.replaceAll("carrot", "banana"));
		
		String dob= "28-08-2018";
		System.out.println(dob.replaceAll("28", "27"));
		
		//lower case and upper case
			String low="amulrani";
		System.out.println(low.toUpperCase());
		System.out.println(low.toLowerCase());
		
		//split  - return type is string array  - only for static array
		
		String sp= "java python javascript ruby";
		String[] l= sp.split(" ");
		System.out.println(l[0]);
		
		for(String e:l) {
			System.out.println(e);
		}
		//or
		
		System.out.println(l[0].toString()); 
		
		
		String course="tamil , english, evs,computer,maths";
		System.out.println("*****" +course);
		String[] courseList= course.split(",");
		System.out.println(courseList[0]);
		
		for (String i : courseList) {
			System.out.println(i);
		}
		
		System.out.println(courseList[2].toString());
		System.out.println(courseList[1] + "______" );
		
		String test= "xXtestingxXselniumxXQTPxXAutomation";
		String[] result=test.split("xX");
		System.out.println("***********" + result[1]);
		System.out.println("***********" + result[4]);
		System.out.println(result.length);
		
		for(String a:result) {
			System.out.println("result -----"+a);
		}
		System.out.println("index zero position"+result[1]);
		
		
		String empInfo= "amulrani:vedahshri:siitha:praveen:IFS:India";
		String[] info=empInfo.split(":");
		System.out.println(empInfo); // to print entire arrary before split
		System.out.println("employee information *******************");
		for(String f: info) {
			System.out.println(f);
		}
		
			
		
	}

}
