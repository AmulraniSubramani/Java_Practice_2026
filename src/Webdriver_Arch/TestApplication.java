package Webdriver_Arch;

public class TestApplication {

	static Webdriver driver;

	public static void main(String[] args) {

		String browser = "safari";

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		
		else if(browser.equalsIgnoreCase("safari")) {
			driver= new SafariDriver();
		}
		
		else {
			System.out.println("Please pass the right browser ");
		}
		
		
		System.out.println(driver.getTitle());
		System.out.println(driver.getUrl());
		
		driver.findElement();
		driver.findElements();
		
		driver.sendKeys("Amulrani");
		
		driver.sendKeys("Amulrani@gmail.com");
		
		driver.click();
		
		driver.close();
	}

}
