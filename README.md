1. Instalar o JDK

    Baixe o instalador do JDK
    Execute o instalador
    Configure a variável de ambiente JAVA_HOME:

    Abra "Variáveis de Ambiente"
    Crie JAVA_HOME apontando para: C:\Program Files\Java\jdk-21 (ajuste conforme sua versão)
    Adicione ao Path: %JAVA_HOME%\bin


2. Instalar o Maven

    Baixe o arquivo ZIP do Maven
    Extraia para: C:\Program Files\Apache\maven
    Configure a variável de ambiente:

    Crie MAVEN_HOME: C:\Program Files\Apache\maven
    Adicione ao Path: %MAVEN_HOME%\bin


3. Baixar Dependências
    bash
    "mvn clean install"


4. Executar Todos os Testes
    bash
    "mvn clean test"

    Executar com Logs Detalhados
    bash
    "mvn clean test -e"

