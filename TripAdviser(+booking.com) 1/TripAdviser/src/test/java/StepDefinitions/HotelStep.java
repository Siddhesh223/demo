package StepDefinitions;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import Pages.HomePage;
import Pages.HotelPage;

public class HotelStep {
	WebDriver driver;
	WebDriverWait wait;// = new WebDriverWait(driver, Duration.ofSeconds(5));
	HomePage hp;
	HotelPage htlPage;
	@Given("user is on the travel website for hotel booking")
	public void user_is_on_the_travel_website() {
	   
		driver = DriverFactory.getDriver();
		driver.get("https://www.tripadvisor.in/");
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	}

	@When("user searches holiday homes in Nairobi")
	public void user_searches_holiday_homes_in_nairobi() throws InterruptedException {
		hp = new HomePage(driver);
		hp.clickHotel();
		hp.searchCity("Nairobi");
		Thread.sleep(3000);
		hp.clickHotelAgain();
		Thread.sleep(2000);
		
	}

	@When("user selects dates from {int}-Dec-{int} to {int}-Dec-{int}")
	public void user_selects_dates_from_dec_to_dec(Integer int1, Integer int2, Integer int3, Integer int4) throws InterruptedException {
		htlPage = new HotelPage(driver, wait);
		htlPage.selectDate();
		
	}

	@When("user selects {int} guests")
	public void user_selects_guests(Integer int1) throws InterruptedException {
		Thread.sleep(3000);
		htlPage.selectGuest(int1);
	}

	@When("user sorts results by highest traveler rating")
	public void user_sorts_results_by_highest_traveler_rating() throws InterruptedException {
	    Thread.sleep(3000);
	    htlPage.sortByRatting();
	    Thread.sleep(3000);
	}

	@Then("user should see {int} holiday homes")
	public void user_should_see_holiday_homes(Integer int1) {
		htlPage.hotelPriceDetails();
	}

	@Then("user should see hotel name, per night cost and total amount")
	public void user_should_see_hotel_name_per_night_cost_and_total_amount() {
		//DriverFactory.quitDriver();
	}



}
