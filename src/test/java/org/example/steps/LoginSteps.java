package org.example.steps;

import org.example.pages.IndexPage;
import org.example.pages.LoginPage;
import org.example.pages.ProductPage;
import org.junit.jupiter.api.Assertions;

import io.cucumber.java.es.Dado;
import io.cucumber.java.it.Quando;
import io.cucumber.java.pt.Então;

public class LoginSteps {

    private LoginPage loginPage = new LoginPage();
    private IndexPage indexPage = new IndexPage();
    private ProductPage produtosPage = new ProductPage();
    
    @Dado("que estou na página de login")
    public void queEstouNaPaginaDeLogin() {
        loginPage.abrirUrl();
    }
    
    @Quando("preencho o email {string}")
    public void preenchoOEmail(String email) {
        loginPage.preecherEmaiLoginPage(email);
    }
    
    @Quando("preencho a senha {string}")
    public void preenchoASenha(String senha) {
        loginPage.preecherSenha(senha);
    }
    
    @Quando("clico no botão de login")
    public void clicoNoBotaoDeLogin() {
        loginPage.clicarEmLogin();
    }
    
    @Então("estou na página inicial")
    public void devoIrAPaginaInicial()  throws InterruptedException {
        boolean logado = indexPage.usuarioEstaLogado();
        Assertions.assertTrue(logado, "O usuário não foi logado com sucesso!");
        
        String nomeUsuario = indexPage.obterNomeUsuario();
        System.out.println("✅ Login realizado com sucesso! Usuário: " + nomeUsuario);
    }

    @Quando("clico em Products")
    public void clicarEmProdutos(){
        indexPage.clicarEmProdutos();
    }

    @Então("deve ser exibido o produto na lista de produtos")
    public void exibirProdutos()  throws InterruptedException {
       boolean logado = produtosPage.produtoExibido();
       Assertions.assertTrue(logado, "O produto não está sendo exibido!");
    }
}