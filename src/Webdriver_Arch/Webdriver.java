package Webdriver_Arch;

public interface Webdriver extends SearchContent {
	@Override
	public void findElement();
	@Override
	public void findElements();
	
	public String getTitle();
	
	public void launchUrl(String url);
	
	public String getUrl();
	
	public void sendKeys(String value);
	
	public void click();
	
	public void close();
	
	
	
}
