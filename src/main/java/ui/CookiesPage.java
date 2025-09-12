package ui;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class CookiesPage {
    public static final Target COOKIES_ACCEPT = Target.the("Accept Cookies")
            .located(By.id("btn_accept_all_cookies"));
    public static final Target DOCUMENT_TYPE_DROPDOWN = Target.the("Document Type Dropdown")
            .located(By.cssSelector(".Dropdown_c_dropdown__relative__zbfiJ"));
    public static final Target CLICK_OPTION_TYPE_DROPDOWN = Target.the("Click drop down option")
            .locatedBy("//li[@data-keyprop='{0}']");
    public static final Target PASSWORD_FIELD = Target.the("Enter Password")
            .located(org.openqa.selenium.By.id("inpPassword"));
    public static final Target USERNAME_FIELD = Target.the("Enter Username")
            .located(org.openqa.selenium.By.id  ("inpDocumentNumber"));
    public static final Target LOGIN_BUTTON = Target.the("Click on the login button")
            .located(By.xpath("//button[@type='submit']"));

    public static final Target MESSAGE_WELCOME_LOGIN = Target.the("Message Welcome")
            .locatedBy("//div[@class='i-subtitle']");

    public static final Target FIELD_INVALID_MESSAGE_USER = Target.the("Message Invalid Field User")
            .located(By.xpath("//label[@for='inpDocumentNumber']/../../../../p"));
    public static final Target FIELD_INVALID_MESSAGE_MODAL_USER = Target.the("Message Invalid Modal User")
            .located(By.xpath("//*[@class='i-spacing-4x i-body']"));
    public static final Target FIELD_INVALID_MESSAGE_PASSWORD = Target.the("Message Invalid Field Password")
            .located(By.xpath("//label[@for='inpPassword']/../../../../p"));
    public static final Target ALERT_INVALID_MESSAGE_PASSWORD = Target.the("Message Invalid Alert Password")
            .located(By.xpath("//*[@class='Alert_c_alert__message__bzoiK i-small i-text-left i-text-gray']"));

}
