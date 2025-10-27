# language: pt
Funcionalidade: Consulta API do Trello

  Cenario: Consultar action do Trello e validar campo list.name
    Dado que eu tenho a URL da API do Trello
    Quando eu envio uma requisição GET para "/1/actions/592f11060f95a3d3d46a987a"
    Então o status code deve ser 200
    E eu exibo o conteúdo do campo "name" da estrutura "list"
    E o campo "name" não deve estar vazio