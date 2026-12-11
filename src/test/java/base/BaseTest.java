package base;

import driver.DriverFactory;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;

import static api.User.deleteUser;

public class BaseTest {

    protected WebDriver driver;
    protected String accessToken = "";

    @Before

    public void setUp() {
        driver = DriverFactory.getDriver();
    }

    @After

    public void quit() {
        driver.quit();
        deleteUser(accessToken);
    }
}
