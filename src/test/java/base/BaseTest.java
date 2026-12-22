package base;

import core.ConfigKeys;
import core.ConfigurationReader;
import core.DriverFactory;
import listeners.TestListener;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import utils.EnvironmentManager;

@Listeners(TestListener.class)
public class BaseTest {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initializeDriver();
        // no se guarda el driver en variable, se usa direct desde el ThreadLocal y abre la URL
        System.out.println("HILO: " + Thread.currentThread().getId() + " - Abriendo navegador");
        DriverFactory.getDriver().get(ConfigurationReader.getProperty(ConfigKeys.URL));
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    @BeforeSuite
    public void beforeSuite() {
        EnvironmentManager.createEnvironmentFile();
    }

    // método helper para uso fácil del driver
    protected WebDriver getDriver() {
        return DriverFactory.getDriver();
    }
}