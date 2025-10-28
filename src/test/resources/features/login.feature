# language: pt
Funcionalidade: Login na Automation Exercise

  Cenario: Login
    Dado que estou na página de login
    Quando preencho o email "testeQA2025_felipe@teste.com.br"
    E preencho a senha "124578Teste"
    E clico no botão de login
    Então estou na página inicial
    
  Cenario: Produtos
    Dado que estou na página index
    E clico em Products
    E clico em Women
    E clico em Dress
    E clico em View Product
    Então estou no detalhamento do produto
 