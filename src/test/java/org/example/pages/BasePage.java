package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.example.core.DriverFactory;
import org.openqa.selenium.By;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage() {
        this.driver = DriverFactory.iniciarDriver(); 
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
    }

    protected WebElement localizar(By locator) {
        if (wait != null) {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        }
        return driver.findElement(locator);
    }
    
    public void clicar(By locator) {
        localizar(locator).click();
    }

    protected void digitar(By locator, String valor) {
        WebElement webElement = localizar(locator);
        webElement.clear();
        webElement.sendKeys(valor);
    }

    protected String localizarTexto(By locator) {
        return localizar(locator).getText();
    }
    

}
