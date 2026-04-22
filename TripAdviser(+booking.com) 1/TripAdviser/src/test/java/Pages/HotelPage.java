package Pages;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HotelPage {
	WebDriver driver;
	WebDriverWait wait;
	Map<String, Integer> hotelPriceMap = new HashMap<>();
	By checkIn = By.xpath("//button[@class='hGFNH z B1 Z BF Gx _S q o W f u G H wSSLS rysjb rUedj']");
	By search = By.xpath("//button[@class='rmyCe _G B- z _S c Wc wSSLS jWkoZ sOtnj']");
	By guest = By.xpath("//button[@data-automation='roomsandguests']");
	By gcount = By.xpath("(//div[@class='ffRYs u k J Cj']//span[@class='biGQs _P ezezH'])[2]");
	By add = By.xpath("//div[@class='ffRYs u k J Cj']//button[@class='MnqWg Gy Ca S5 _S _H _W u j y wSSLS' and @title='Set adult count to one more']");
	By sort = By.xpath("//button[@class='uAqpR _G B- _S _W _T c G_']");
	By srt = By.xpath("//span[@class='PqcNG' and text()='Traveller Ranked']");
	By gUpdate = By.xpath("//button[@data-automation='guestsUpdateBtn']");
	By hName = By.xpath("//h3[@class='biGQs _P OgHoE']");
	By hprice = By.xpath("//span[@class='kEOGy f']//span[@data-automation='metaRegularPrice']");
	public HotelPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}
	public void selectDate() throws InterruptedException {
		while(true) {
			By monthYear = By.xpath("(//div[@class='CNFtj']//div[@class='zoFap c']//span[@class='hlqcg'])[1]");
			Thread.sleep(1000);
			String monthYearString = driver.findElement(monthYear).getText();
			if(monthYearString.equals("May 2026")) {
				break;
			}
			driver.findElement(By.xpath("//button[@data-testid='nav_next']")).click();
		}
		driver.findElement(By.cssSelector("td[data-day='2026-05-21'] button")).click();

        // Select check-out date: 26 April 2026 (5 days later)
        driver.findElement(By.cssSelector("td[data-day='2026-05-26'] button")).click();
//        Thread.sleep(1000);
        driver.findElement(search).click();
	}
	public void selectGuest(int int1) throws InterruptedException {
		WebElement Guest = wait.until(ExpectedConditions.elementToBeClickable(guest));
		//driver.findElement(guest).click();
		Guest.click();
		int gustCount = Integer.parseInt(driver.findElement(gcount).getText());
		while(gustCount < int1) {
			driver.findElement(add).click();
			gustCount++;
			Thread.sleep(2000);
		}
		driver.findElement(gUpdate).click();
	}
	public void sortByRatting() throws InterruptedException {
		driver.findElement(sort).click();
		Thread.sleep(1000);
		driver.findElement(srt).click();
	}
	public void hotelPriceDetails() {
		List<WebElement> hNames = driver.findElements(hName);
		List<WebElement> hPrices = driver.findElements(hprice);
		for(int i = 0; i<3; i++) {
			String hotelName = hNames.get(i).getText();
			String hotelPrice = hPrices.get(i).getText();
			hotelPrice = hotelPrice.replaceAll("₹", "");
			hotelPrice = hotelPrice.replaceAll(",", "");
			hotelPrice = hotelPrice.trim();
			System.out.println("--- "+hotelName+" ---- "+hotelPrice);
			hotelPriceMap.put(hotelName,Integer.parseInt(hotelPrice));
		}
	}
}
