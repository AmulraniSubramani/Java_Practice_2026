package Webdriver_Arch;

public class ChromeDriver implements Webdriver {

	public ChromeDriver() {
		System.out.println("launch chrome ");
	}
	
	@Override
	public void findElement() {
		System.out.println("---findelement");
		
	}

	@Override
	public void findElements() {
		System.out.println("Find Elements ---");
		
	}

	@Override
	public String getTitle() {
		return "title of the page";
		
	}

	@Override
	public void launchUrl(String url) {
		System.out.println("launch url :" + url);
		
	}

	@Override
	public String getUrl() {
		return "http://www.amazon.com"; 
		
	}

	@Override
	public void sendKeys(String value) {
		System.out.println(" enter value: " + value);
		
	}

	@Override
	public void click() {
		System.out.println("Click");
		
	}

	@Override
	public void close() {
		System.out.println("close the browser");
		
	}

}
