package OOP_Encapsulation;

public class Launch_browser {

	
	
	private void checkRam() {
		System.out.println("Checking ram");
	}

	private void checkOSCompatible() {
		System.out.println("checking OSCompatible");
	}

	private void checkStorage() {
		System.out.println("Checking storage");
	}
	
	public void launchBrowser() {
		System.out.println("launching browser");
		checkOSCompatible();
		checkRam();
		checkStorage();
		System.out.println("chrome is launched");
	}
}
