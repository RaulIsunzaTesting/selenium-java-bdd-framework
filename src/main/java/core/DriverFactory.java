package core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
    // cada hilo tiene su propio driver, no se pisan entre sí
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public static void initializeDriver() {
        // si un hilo ya tiene un driver, se cierra antes. Esto drivers huérfanos cuando un test falla a la mitad.
        if (DRIVER.get() != null) {
            quitDriver();
        }

        String browser = ConfigurationReader.getProperty(ConfigKeys.BROWSER);
        WebDriver driver = switch (browser.toLowerCase()) {
            case "firefox" -> new FirefoxDriver();
            case "chrome" -> new ChromeDriver();
            case "edge" -> new EdgeDriver();
            default -> throw new IllegalArgumentException("Navegador no existente " + browser);
        };
        DRIVER.set(driver);
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            // remove() es obligatorio en paralelo, si no el ThreadLocal queda con un driver muerto y el siguiente test del mismo hilo falla
            DRIVER.remove();
        }
    }
}