package Interface;

public interface Us_Medical extends WHO_Interface {

		//min fees
		int min_fees=10;
		public  void cardioService();
		public void orthoService();
		public void dentalService();
		public void dermaService();
		public void emergency();
		
		//can have static method witht he baby
		 
		public static void medicalEquipment() {
			System.out.println("US-- medical equipment");
		}
		
		//can  have default method with the body  // can access with child class reference varaible
		default  void medicalCertificate() {
			System.out.println("us--- medical certificate");
		}
}
