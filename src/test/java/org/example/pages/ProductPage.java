package org.example.pages;

import org.openqa.selenium.By;

public class ProductPage extends BasePage {
    private final String url = "https://www.automationexercise.com";

    private final By women = By.xpath("//a[@href='#Women']"); 

    private final By dress = By.cssSelector("a[href='/category_products/1']");

    private final By viewProduct = By.cssSelector("a[href='/product_details/3']");

    private final By nomeProduto = By.xpath("//h2[contains(text(), 'Sleeveless')]");

    public ProductPage abrirUrl() {
        driver.get(url);
        return this;
    }


    public boolean detalharProduto() {
        try {
            return localizar(nomeProduto).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clicarEmWomen() {
        clicar(women);
    }

    public void clicarEmDress() {
        clicar(dress);
    }

    public void clicarEmViewProducts() {
        clicar(viewProduct);
    }
}
