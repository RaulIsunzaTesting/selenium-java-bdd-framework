package core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public static void initializeDriver() {
        if (DRIVER.get() != null) {
            quitDriver();
        }

        String browser = ConfigurationReader.getProperty(ConfigKeys.BROWSER);
        // CAMBIO: Leemos si headless viene en true o false desde properties
        boolean headless = Boolean.parseBoolean(ConfigurationReader.getProperty(ConfigKeys.HEADLESS));

        WebDriver driver = switch (browser.toLowerCase()) {
            case "firefox" -> {
                // CAMBIO: Firefox necesita su propio Options para headless
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (headless) {
                    firefoxOptions.addArguments("-headless");
                }
                yield new FirefoxDriver(firefoxOptions);
            }
            case "chrome" -> {
                // CAMBIO: Chrome usa --headless=new, es el modo nuevo y más estable
                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) {
                    chromeOptions.addArguments("--headless=new");
                    chromeOptions.addArguments("--window-size=1920,1080");
                }
                yield new ChromeDriver(chromeOptions);
            }
            case "edge" -> {
                // CAMBIO: Edge usa lo mismo que Chrome porque es Chromium
                EdgeOptions edgeOptions = new EdgeOptions();
                if (headless) {
                    edgeOptions.addArguments("--headless=new");
                    edgeOptions.addArguments("--window-size=1920,1080");
                }
                yield new EdgeDriver(edgeOptions);
            }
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
            DRIVER.remove();
        }
    }
}