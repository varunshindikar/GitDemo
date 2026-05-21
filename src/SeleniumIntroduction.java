import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SeleniumIntroduction {

	public static void main(String[] args) {
			
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\varun\\Desktop\\Automation Testing\\chromedriver latest 24-05-2024\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	
	WebDriver driver = new ChromeDriver();

	driver.get("https://google.com");
	System.out.println(driver.getTitle());
	driver.close();
	driver.quit();
	
	}
}
