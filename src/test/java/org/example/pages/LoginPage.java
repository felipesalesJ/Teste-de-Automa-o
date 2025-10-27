package org.example.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    private final String url = "https://www.automationexercise.com/login";

    private final By emailLogin = By.xpath("//input[@data-qa='login-email']");
    private final By senhaLogin = By.xpath("//input[@data-qa='login-password']");
    private final By loginButton = By.xpath("//button[@data-qa='login-button']");


    public LoginPage abrirUrl() {
        driver.get(url);
        return this;
    }

    public LoginPage preecherEmaiLoginPage(String email) {
        digitar(emailLogin, email);
        return this;
    }

    public LoginPage preecherSenha(String senha) {
        digitar(senhaLogin, senha);
        return this;
    }

    public void clicarEmLogin() {
        clicar(loginButton);
    }
}
