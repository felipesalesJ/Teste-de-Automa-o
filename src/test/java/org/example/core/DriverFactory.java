package org.example.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> webDriver = new ThreadLocal<>();

    public static void abrirBrowser() {
        if(webDriver.get() == null){
            ChromeOptions chromeOptions = new ChromeOptions();
            
            chromeOptions.addArguments("--start-maximized");
            chromeOptions.addArguments("--disable-dev-shm-usage");

            WebDriverManager.chromedriver().setup();

            webDriver.set(new ChromeDriver(chromeOptions));
        }
    }

    public static WebDriver iniciarDriver(){
        if (webDriver.get() == null) {
            abrirBrowser();
        }
        return webDriver.get();
    }

    public static void fecharBrowser(){
        WebDriver driver = webDriver.get();
        if (driver != null) {
            driver.quit();
            webDriver.remove();
        }
    }
}
