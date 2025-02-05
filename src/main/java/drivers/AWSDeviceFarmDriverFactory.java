package drivers;

import net.serenitybdd.model.environment.ConfiguredEnvironment;
import net.thucydides.model.util.EnvironmentVariables;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.devicefarm.DeviceFarmClient;
import software.amazon.awssdk.services.devicefarm.model.CreateTestGridUrlRequest;
import software.amazon.awssdk.services.devicefarm.model.CreateTestGridUrlResponse;

import java.net.URL;
import java.util.concurrent.TimeUnit;

public class AWSDeviceFarmDriverFactory {

    private static final EnvironmentVariables environmentVariables = ConfiguredEnvironment.getEnvironmentVariables();
    private static final String DEVICE_FARM_ARN = environmentVariables.getProperty("serenity.arn.deviceFarm");

    private static final Region AWS_REGION = Region.US_WEST_2;

    private static DeviceFarmClient client = DeviceFarmClient.builder()
            .region(AWS_REGION)
            .credentialsProvider(DefaultCredentialsProvider.create())
            .build();

    public static WebDriver createRemoteDriver(String browser) throws Exception {
        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--incognito");
                chromeOptions.addArguments("--lang=es");
                chromeOptions.addArguments("--start-maximized");
                return createRemoteWebDriver(chromeOptions);
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("-private");
                firefoxOptions.addArguments("--lang=es");
                firefoxOptions.addArguments("--start-maximized");
                return createRemoteWebDriver(firefoxOptions);
            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments("-inprivate");
                edgeOptions.addArguments("--lang=es");
                edgeOptions.addArguments("--start-maximized");
                return createRemoteWebDriver(edgeOptions);
            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }
    }

    private static WebDriver createRemoteWebDriver(Capabilities options) throws Exception {
        CreateTestGridUrlRequest request = CreateTestGridUrlRequest.builder()
                .expiresInSeconds(300)
                .projectArn(DEVICE_FARM_ARN)
                .build();

        CreateTestGridUrlResponse response = client.createTestGridUrl(request);
        URL testGridUrl = new URL(response.url());

        WebDriver driver = new RemoteWebDriver(testGridUrl, options);
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        return driver;
    }
}