package hooks;

import core.ConfigKeys;
import core.ConfigurationReader;
import core.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    @Before
    public void setUp() {
        DriverFactory.initializeDriver();
        DriverFactory.getDriver().get(ConfigurationReader.getProperty(ConfigKeys.URL));
    }

    @After
    public void tearDown() {
        // quit con remove() para limpiar el hilo
        DriverFactory.quitDriver();
    }
}