package org.example.steps;

import org.example.pages.IndexPage;
import org.example.pages.ProductPage;
import org.junit.jupiter.api.Assertions;

import io.cucumber.java.es.Dado;
import io.cucumber.java.it.Quando;
import io.cucumber.java.pt.Então;

public class ProdutosSteps {

    private IndexPage indexPage = new IndexPage();
    private ProductPage produtosPage = new ProductPage();

    @Dado("que estou na página index")
    public void queEstouNaPaginaDeLogin() {
        produtosPage.abrirUrl();
    }

    @Quando("clico em Products")
    public void clicarEmProdutos(){
        indexPage.clicarEmProdutos();
    }

    @Quando("clico em Women")
    public void clicarEmWomen(){
        produtosPage.clicarEmWomen();
    }

    @Quando("clico em Dress")
    public void clicarEmDress(){
        produtosPage.clicarEmDress();
    }

    @Quando("clico em View Product")
    public void clicarEmViewProduct(){
        produtosPage.clicarEmViewProducts();
    }
    
    @Então("estou no detalhamento do produto")
    public void devoIrADetalhamentoProduto()  throws InterruptedException {
        boolean produtoDetalhado = produtosPage.detalharProduto();
        Assertions.assertTrue(produtoDetalhado, "O usuário não foi logado com sucesso!");
        
        System.out.println("Sleeveless Dress aberto com sucesso!");
    }

    
}
