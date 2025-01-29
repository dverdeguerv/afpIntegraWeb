package drivers;

import net.serenitybdd.model.environment.ConfiguredEnvironment;
import net.thucydides.model.util.EnvironmentVariables;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.devicefarm.DeviceFarmClient;
import software.amazon.awssdk.services.devicefarm.model.CreateTestGridUrlRequest;
import software.amazon.awssdk.services.devicefarm.model.CreateTestGridUrlResponse;

import java.net.URL;
import java.util.concurrent.TimeUnit;

public class AWSDeviceFarmDriverFactory {

    private static final EnvironmentVariables environmentVariables = ConfiguredEnvironment.getEnvironmentVariables();
    private static final String DEVICE_FARM_ARN = environmentVariables.getProperty("serenity.arn.deviceFarm");

    private static final String AWS_ACCESS_KEY_ID = "AKIA2ZAFSHXY2PVNXCQW";
    private static final String AWS_SECRET_ACCESS_KEY = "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";
    private static final Region AWS_REGION = Region.US_WEST_2;

    private static DeviceFarmClient client = DeviceFarmClient.builder()
            .region(AWS_REGION)
            .credentialsProvider(StaticCredentialsProvider.create(
                    AwsBasicCredentials.create(AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY)))
            .build();

    public static WebDriver createRemoteDriver(String browser) throws Exception {
        String executionEnv = System.getenv("EXECUTION_ENV");
        if ("AWS".equalsIgnoreCase(executionEnv)) {
            return createAWSRemoteDriver(browser);
        } else {
            return createLocalDriver(browser);
        }
    }

    private static WebDriver createAWSRemoteDriver(String browser) throws Exception {
        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--start-maximized");
                chromeOptions.addArguments("--disable-popup-blocking");
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--no-default-browser-check");
                chromeOptions.addArguments("--no-first-run");
                chromeOptions.addArguments("--allow-running-insecure-content");
                chromeOptions.addArguments("--ignore-certificate-errors");
                chromeOptions.addArguments("--disable-infobars");
                chromeOptions.addArguments("--disable-extensions");
                chromeOptions.addArguments("--disable-web-security");
                chromeOptions.addArguments("--disable-blink-features=AutomationControlled");
                chromeOptions.addArguments("--incognito");
                chromeOptions.addArguments("--disable-features=IsolateOrigins,site-per-process"); // Deshabilitar aislamiento de sitios
                return createRemoteWebDriver(chromeOptions);
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--start-maximized");
                firefoxOptions.addPreference("dom.disable_open_during_load", true);
                firefoxOptions.addPreference("dom.webnotifications.enabled", false);
                firefoxOptions.addPreference("browser.shell.checkDefaultBrowser", false);
                firefoxOptions.addPreference("network.http.prompt-temp-redirect", false);
                firefoxOptions.addPreference("permissions.default.desktop-notification", 2);
                firefoxOptions.addPreference("permissions.default.geo", 2);
                firefoxOptions.addPreference("permissions.default.camera", 2);
                firefoxOptions.addPreference("permissions.default.microphone", 2);
                firefoxOptions.addPreference("permissions.default.xr", 2);
                firefoxOptions.addArguments("-private");
                firefoxOptions.addPreference("dom.popup_allowed_events", "click dblclick mousedown pointerdown");
                return createRemoteWebDriver(firefoxOptions);
            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.setCapability("ms:edgeChromium", true);
                edgeOptions.addArguments("--start-maximized");
                edgeOptions.addArguments("--disable-popup-blocking");
                edgeOptions.addArguments("--disable-notifications");
                edgeOptions.addArguments("--no-default-browser-check");
                edgeOptions.addArguments("--no-first-run");
                edgeOptions.addArguments("--allow-running-insecure-content");
                edgeOptions.addArguments("--ignore-certificate-errors");
                edgeOptions.addArguments("--disable-infobars");
                edgeOptions.addArguments("--disable-extensions");
                edgeOptions.addArguments("--disable-web-security");
                edgeOptions.addArguments("--disable-blink-features=AutomationControlled");
                edgeOptions.addArguments("--inprivate");
                edgeOptions.addArguments("--disable-features=IsolateOrigins,site-per-process"); // Deshabilitar aislamiento de sitios
                return createRemoteWebDriver(edgeOptions);
            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }
    }

    private static WebDriver createLocalDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--start-maximized");
                chromeOptions.addArguments("--disable-popup-blocking");
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--no-default-browser-check");
                chromeOptions.addArguments("--no-first-run");
                chromeOptions.addArguments("--allow-running-insecure-content");
                chromeOptions.addArguments("--ignore-certificate-errors");
                chromeOptions.addArguments("--disable-infobars");
                chromeOptions.addArguments("--disable-extensions");
                chromeOptions.addArguments("--disable-web-security");
                chromeOptions.addArguments("--disable-blink-features=AutomationControlled");
                chromeOptions.addArguments("--incognito");
                chromeOptions.addArguments("--disable-features=IsolateOrigins,site-per-process"); // Deshabilitar aislamiento de sitios
                return new ChromeDriver(chromeOptions);
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--start-maximized");
                firefoxOptions.addPreference("dom.disable_open_during_load", true);
                firefoxOptions.addPreference("dom.webnotifications.enabled", false);
                firefoxOptions.addPreference("browser.shell.checkDefaultBrowser", false);
                firefoxOptions.addPreference("network.http.prompt-temp-redirect", false);
                firefoxOptions.addPreference("permissions.default.desktop-notification", 2);
                firefoxOptions.addPreference("permissions.default.geo", 2);
                firefoxOptions.addPreference("permissions.default.camera", 2);
                firefoxOptions.addPreference("permissions.default.microphone", 2);
                firefoxOptions.addPreference("permissions.default.xr", 2);
                firefoxOptions.addArguments("-private");
                firefoxOptions.addPreference("dom.popup_allowed_events", "click dblclick mousedown pointerdown");
                return new FirefoxDriver(firefoxOptions);
            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.setCapability("ms:edgeChromium", true);
                edgeOptions.addArguments("--start-maximized");
                edgeOptions.addArguments("--disable-popup-blocking");
                edgeOptions.addArguments("--disable-notifications");
                edgeOptions.addArguments("--no-default-browser-check");
                edgeOptions.addArguments("--no-first-run");
                edgeOptions.addArguments("--allow-running-insecure-content");
                edgeOptions.addArguments("--ignore-certificate-errors");
                edgeOptions.addArguments("--disable-infobars");
                edgeOptions.addArguments("--disable-extensions");
                edgeOptions.addArguments("--disable-web-security");
                edgeOptions.addArguments("--disable-blink-features=AutomationControlled");
                edgeOptions.addArguments("--inprivate");
                edgeOptions.addArguments("--disable-features=IsolateOrigins,site-per-process"); // Deshabilitar aislamiento de sitios
                return new EdgeDriver(edgeOptions);
            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }
    }

    private static WebDriver createRemoteWebDriver(Capabilities options) throws Exception {
        CreateTestGridUrlRequest request = CreateTestGridUrlRequest.builder()
                .expiresInSeconds(600) // Aumentar el tiempo de expiración
                .projectArn(DEVICE_FARM_ARN)
                .build();

        CreateTestGridUrlResponse response = client.createTestGridUrl(request);
        URL testGridUrl = new URL(response.url());

        WebDriver driver = new RemoteWebDriver(testGridUrl, options);
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS); // Aumentar el tiempo de espera implícita
        return driver;
    }
}