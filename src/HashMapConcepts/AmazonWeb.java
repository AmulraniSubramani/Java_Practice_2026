package HashMapConcepts;

import java.util.HashMap;

public class AmazonWeb {

	public void doLogin(String un, String pwd) {
		System.out.println(un  + ":::" + pwd);
	}
	
	public HashMap<String, String> getCrendentialsInfo() {
		//key-- role (admin
		//value - credentials (admin:admin)
		HashMap<String, String> credMap= new HashMap<String,String>();
		credMap.put("customer", "vedahsri@gmail.com:vedashri@123");
		credMap.put("seller", "anulekha@gmail.com:anulekha@123");
		credMap.put("partner", "amulrani@gmail.com:amulrani@123");
		credMap.put("admin", "praveen@gmail.com:praveen@123");
		return credMap;
	}
	public static void main(String[] args) {
		AmazonWeb obj= new AmazonWeb();
		String cred =obj.getCrendentialsInfo().get("customer");
		String username=cred.split(":")[0];
		String password=cred.split(":")[1];
		obj.doLogin(username, password);
		
	}

}
