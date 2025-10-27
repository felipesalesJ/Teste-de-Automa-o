# language: pt
Funcionalidade: Login na Automation Exercise

  Cenario: Login
    Dado que estou na página de login
    Quando preencho o email "testeQA2025_felipe@teste.com.br"
    E preencho a senha "124578Teste"
    E clico no botão de login
    Então estou na página inicial
    E clico em Products
    Então deve ser exibido o produto na lista de produtos
    


 