package HashMapConcepts;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Employee {

	public static void main(String[] args) {
		// hash map is used to store the value with key and value format
		//<key,value>
		//name:macbook
		//price:150d
		//seller:apple
		//address:US
		
		HashMap<String, String> empMap= new HashMap<String,String>();
		//or 
//		HashMap<String, String> empMap= new LinkedHashMap<String,String>();
		empMap.put("QTP", "Functional testing tool");
		empMap.put("Postman", "APY testing tool");
		empMap.put("Selenium", "Functional web testing tool");
		empMap.put("JMeter", "Load testing tool");
		empMap.put("Postman", "API DOC testing tool");
		empMap.put(null, "no toll");
		System.out.println(empMap);
		empMap.put("playwright",null);
		
		//to fetch somespecific values
		System.out.println("--------------");
		System.out.println(empMap.get("QTP"));
		System.out.println(empMap.get("cypress"));
		System.out.println(empMap.get("Postman"));
		System.out.println(empMap.get(null));
		System.out.println(empMap.get("playwright"));

		//for loop
//		for (Map.Entry<String, String> e: empMap.entrySet()) {
//			String key =e.getKey();
//			String value=e.getValue();
//			System.out.println(key +" :" + value);
//		}
		System.out.println("--------------");
		// using lamda :
		empMap.forEach((k,v) ->System.out.println(k + ":" + v));
		
		
		

	}

}
