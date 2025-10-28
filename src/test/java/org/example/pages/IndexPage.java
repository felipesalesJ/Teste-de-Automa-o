package org.example.pages;

import org.openqa.selenium.By;

public class IndexPage extends BasePage{
    private final By mensagemLogado = By.xpath("//a[contains(., 'Logged in as')]");
    private final By nomeUsuario = By.xpath("//a[contains(., 'Logged in as')]/b");
    private final By linkProdutos = By.cssSelector("a[href='/products']");    

    public boolean usuarioEstaLogado() {
        try {
            return localizar(mensagemLogado).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public String obterNomeUsuario() {
        return localizarTexto(nomeUsuario);
    }

    public void clicarEmProdutos() {
        clicar(linkProdutos);
    }
}
