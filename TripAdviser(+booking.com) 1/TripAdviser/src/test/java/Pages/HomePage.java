package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class HomePage {
	WebDriver driver;
	By hotel = By.xpath("//*[@id=\"lithium-root\"]/main/div[2]/div[1]/button[2]");
	By search = By.xpath("//*[@id=\"lithium-root\"]/main/div[3]/div/div/div[2]/div/form/div/div/div/div/input");
	By hotel2 = By.xpath("//*[@id=\"lithium-root\"]/span/header/span/div/div/div[1]/div/div/div[1]/div/div/button[2]");
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
	public void clickHotel() {
		driver.findElement(hotel).click();
	}
	public void searchCity(String city) throws InterruptedException {
		driver.findElement(search).click();
		Thread.sleep(1000);
		driver.findElement(search).sendKeys(city+Keys.ENTER);
	}
	public void clickHotelAgain() {
		driver.findElement(hotel2).click();
	}
	public void searchCruise() throws InterruptedException{
		driver.get("https://booking.com/");
		//driver.navigate().to("https://www.tripadvisor.in/Cruises");

	}
}
