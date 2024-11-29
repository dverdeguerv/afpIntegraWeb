package net.as.seleniumtest;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.net.*;
import java.lang.Thread;

import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.devicefarm.*;
import software.amazon.awssdk.services.devicefarm.model.*;


/**
 * Unit test for simple App.
 */
public class AppTest 
{

    
    private static RemoteWebDriver driverChrome;
    private static RemoteWebDriver driverFirefox;
    

    @BeforeAll
    public static void setUp() {
        String myProjectARN = "arn:aws:devicefarm:us-west-2:846541480997:testgrid-project:29161aa5-cec7-48d7-9b73-9a917419875b";
        DeviceFarmClient client  = DeviceFarmClient.builder().region(Region.US_WEST_2).build();
        CreateTestGridUrlRequest request = CreateTestGridUrlRequest.builder()
                .expiresInSeconds(300)        // 5 minutes
                .projectArn(myProjectARN)
                .build();

        URL testGridUrl = null;
        try {
            CreateTestGridUrlResponse response = client.createTestGridUrl(request);
            testGridUrl = new URL(response.url());
        } catch (Exception e) {
            e.printStackTrace();
        }
        Assertions.assertNotNull(testGridUrl);

        DesiredCapabilities desired_firefox = new DesiredCapabilities();
        desired_firefox.setCapability("browserName","firefox");
        desired_firefox.setCapability("browserVersion", "latest");
        //desired_firefox.setCapability("platform", "windows");
        driverFirefox = new RemoteWebDriver(testGridUrl, desired_firefox);

        DesiredCapabilities desired_chrome = new DesiredCapabilities();
        desired_chrome.setCapability("browserName","chrome");
        desired_chrome.setCapability("browserVersion", "latest");
        //desired_chrome.setCapability("platform", "windows");
        driverChrome = new RemoteWebDriver(testGridUrl, desired_chrome);

    }

    
    @Test
    public void chromeRemoto() {
        /* 
        URL gridUrl;

        try {
            gridUrl = new URL("http://localhost:4444");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        ChromeOptions options = new ChromeOptions();
        options.setCapability("se:recordVideo", true);
        options.setCapability("se:timeZone", "US/Pacific");
        options.setCapability("se:screenResolution", "1920x1080");

        WebDriver driver = new RemoteWebDriver(gridUrl, options);
        */

        driverChrome.get("https://test.afpintegra.pe");

        String title = driverChrome.getTitle();
        assertEquals("Somos AFP Integra | Tenemos la comisión sobre el fondo más baja del mercado", title);

        driverChrome.manage().timeouts().implicitlyWait(Duration.ofMillis(500));

        WebElement btnAcceptAllCookies= driverChrome.findElement(By.id("btn_accept_all_cookies"));
        btnAcceptAllCookies.click();

        driverChrome.manage().timeouts().implicitlyWait(Duration.ofMillis(500));

        WebElement btnAgencias= driverChrome.findElement(By.id("home__go_to_dashboard__my_account_button"));
        btnAgencias.click();

        driverChrome.manage().timeouts().implicitlyWait(Duration.ofMillis(500));
        
        WebElement dniBox = driverChrome.findElement(By.id("inpDocumentNumber"));
        WebElement passwordBox = driverChrome.findElement(By.id("inpPassword"));
        dniBox.sendKeys("72159283");
        passwordBox.sendKeys("Cercania2024");
        driverChrome.manage().timeouts().implicitlyWait(Duration.ofMillis(500));
        WebElement submitButton = driverChrome.findElement(By.cssSelector("button[type=submit]"));
        submitButton.click();

        driverChrome.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        WebElement btnDepositoAPV= driverChrome.findElement(By.id("btn_dashboard_redirect_deposit_apvsf"));
        
        driverChrome.manage().timeouts().implicitlyWait(Duration.ofMillis(500));
        String titulo = driverChrome.getTitle();
        assertEquals("Mi Cuenta | AFP Integra", titulo);
        
        //WebElement message = driverChrome.findElement(By.id("message"));
        //String value = message.getText();
        //assertEquals("Received!", value);

    }

    @Test
    public void firefoxRemoto() {

        /* 
        URL gridUrl;

        try {
            gridUrl = new URL("http://localhost:4444");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        FirefoxOptions options = new FirefoxOptions();

        WebDriver driver = new RemoteWebDriver(gridUrl, options);
        */

        driverFirefox.get("https://www.selenium.dev/selenium/web/web-form.html");

        String title = driverFirefox.getTitle();
        assertEquals("Web form", title);

        driverFirefox.manage().timeouts().implicitlyWait(Duration.ofMillis(500));

        WebElement textBox = driverFirefox.findElement(By.name("my-text"));
        WebElement submitButton = driverFirefox.findElement(By.cssSelector("button"));

        textBox.sendKeys("Selenium");
        submitButton.click();

        WebElement message = driverFirefox.findElement(By.id("message"));
        String value = message.getText();
        assertEquals("Received!", value);
    }

    @AfterAll
    public static void teardown() {
        driverChrome.quit();
        driverFirefox.quit(); 
    }

}
