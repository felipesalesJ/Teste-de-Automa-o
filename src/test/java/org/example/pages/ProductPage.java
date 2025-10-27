package org.example.pages;

import org.openqa.selenium.By;

public class ProductPage extends BasePage {
    private final String url = "https://www.automationexercise.com";

    private final By produto1 = By.cssSelector("a[href='/product_details/1']");

    public ProductPage abrirUrl() {
        driver.get(url);
        return this;
    }

    public boolean produtoExibido() {
        try {
            return localizar(produto1).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

}
