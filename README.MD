# Projeto DDEX

Este projeto é uma aplicação Java baseada no framework Spring Boot, desenvolvida para processar mensagens no formato DDEX. Ele utiliza Maven como gerenciador de dependências e segue uma arquitetura modular para facilitar a manutenção e escalabilidade.

##Documentação DDEX
- **Recording Data and Rights Notification** :   https://rdrn.ddex.net/recording-data-and-rights-notification/
- **DDEX Data Dictionary RDRN-15**: https://service.ddex.net/dd/DD-RDRN-15/
- **INDEX RDRN-15**: https://service.ddex.net/dd/DD-RDRN-15/dd/index.html 

## Tecnologias Utilizadas

- **Java**: Linguagem principal do projeto.
- **Spring Boot**: Framework para desenvolvimento rápido de aplicações Java.
- **Maven**: Gerenciador de dependências e build.
- **Hibernate**: Framework ORM para persistência de dados.
- **Jackson**: Serialização e desserialização de JSON.
- **Jakarta XML Bind (JAXB)**: Processamento de XML.
- **Lombok**: Redução de boilerplate no código.

## Estrutura do Projeto

- **`br.org.abramus.ddex.model`**: Contém as classes de modelo que representam as mensagens DDEX.
- **`application.yml`**: Arquivo de configuração para propriedades da aplicação.
- **Dependências**: Gerenciadas no arquivo `pom.xml`.

## Pré-requisitos

- **Java 21+**: Certifique-se de ter o JDK instalado.
- **Maven 3.8+**: Necessário para gerenciar o build e as dependências.
- **Banco de Dados**: Configurado no `application.yml` (ex.: Oracle, PostgreSQL).

## Configuração

1. Clone o repositório:
   ```bash
   git clone https://bitbucket.org/abramusbr/ddex.git
   ```

## Execução

Para rodar a aplicação localmente:

```bash
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`.
Documentação da API estará em: `http://localhost:8080/ddex/swagger-ui/index.html`.


## Testes

Para executar os testes:

```bash
mvn test
```

## Contribuição

1. Crie um branch para sua feature:
   ```bash
   git checkout -b feature/nome-da-feature
   ```

2. Faça suas alterações e envie um pull request para o branch `develop`.

## Licença

Este projeto é propriedade da **Abramus** e está sujeito às suas políticas internas.