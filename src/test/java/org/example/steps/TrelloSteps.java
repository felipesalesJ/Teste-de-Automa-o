package org.example.steps;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;

public class TrelloSteps {
    
    private Response response;
    private String listName;
    
    @Dado("que eu tenho a URL da API do Trello")
    public void queEuTenhoAUrlDaApiDoTrello() {
        RestAssured.baseURI = "https://api.trello.com";
    }
    
    @Quando("eu envio uma requisição GET para {string}")
    public void euEnvioUmaRequisicaoGETPara(String endpoint) {
        response = RestAssured
                .given()
                    .log().all()
                .when()
                    .get(endpoint)
                .then()
                    .log().all()
                    .extract()
                    .response();
    }
    
    @Então("o status code deve ser {int}")
    public void oStatusCodeDeveSer(Integer statusCode) {
        int actualStatusCode = response.getStatusCode();
        Assertions.assertEquals(statusCode, actualStatusCode, 
            "Status code esperado: " + statusCode + ", mas foi: " + actualStatusCode);
        System.out.println("Status code validado: " + actualStatusCode);
    }
    
    @Então("eu exibo o conteúdo do campo {string} da estrutura {string}")
    public void euExiboOConteudoDoCampoDaEstrutura(String campo, String estrutura) {
        listName = response.jsonPath().getString("data." + estrutura + "." + campo);
        System.out.println("Conteúdo do campo '" + campo + "' na estrutura '" + estrutura + "': " + listName);
        
        Assertions.assertNotNull(listName, 
            "O campo '" + campo + "' não foi encontrado na estrutura '" + estrutura + "'");
        System.out.println("Campo validado com sucesso!");
    }
    
    @Então("o campo {string} não deve estar vazio")
    public void oCampoNaoDeveEstarVazio(String campo) {
        Assertions.assertNotNull(listName, "O campo '" + campo + "' está null");
        Assertions.assertFalse(listName.trim().isEmpty(), 
            "O campo '" + campo + "' está vazio");
        System.out.println("Campo '" + campo + "' não está vazio");
    }
}