package com.automation.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;

public class LoginStepDefinitions {
    
    private WebDriver driver;
    private static final String BASE_URL = "https://www.saucedemo.com/";
    private static final String USERNAME = "standard_user";
    private static final String PASSWORD = "secret_sauce";
    
    @Given("user on login page")
    public void user_on_login_page() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get(BASE_URL);
    }
    
    @When("user enters username and password")
    public void user_enters_username_and_password() {
        WebElement usernameField = driver.findElement(By.id("user-name"));
        WebElement passwordField = driver.findElement(By.id("password"));
        
        usernameField.sendKeys(USERNAME);
        passwordField.sendKeys(PASSWORD);
    }
    
    @And("Clicks on login Button")
    public void clicks_on_login_button() {
        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();
    }
    
    @Then("user is navigated to home page")
    public void user_is_navigated_to_home_page() {
        // Verify that we are on the home page by checking for a unique element
        // The home page should have the products container or title
        WebElement productsTitle = driver.findElement(By.className("title"));
        Assert.assertTrue("User should be on home page", 
            productsTitle.isDisplayed() && productsTitle.getText().equals("Products"));
    }
    
    @And("Close the browser")
    public void close_the_browser() {
        if (driver != null) {
            driver.quit();
        }
    }
}

