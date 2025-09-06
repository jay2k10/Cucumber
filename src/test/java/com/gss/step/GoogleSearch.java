package com.gss.step;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class GoogleSearch {
    static WebDriver driver;

    @Given("navigate to the google home page")
    public void navigate_to_the_google_home_page() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("http://www.google.com");

    }

    @When("enter {string} in search field")
    public void enter_in_search_field(String string) {
        driver.findElement(By.xpath("//textarea[@name = 'q']")).sendKeys("jay shankar");

    }

    @Then("quit the browser")
    public void quit_the_browser() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();

    }
}
