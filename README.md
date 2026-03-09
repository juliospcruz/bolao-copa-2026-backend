# 🏆 Bolão Copa do Mundo 2026 - API Backend

Este é o backend de um sistema de Bolão para a Copa do Mundo de 2026, desenvolvido para demonstrar habilidades em **Java 21**, **Spring Boot 3** e **PostgreSQL**.

A aplicação gerencia seleções, usuários, partidas e calcula automaticamente a pontuação baseada nos palpites (Predictions).

## 🚀 Tecnologias Utilizadas
* **Java 21**
* **Spring Boot 3.5.11**
* **Spring Data JPA** (Persistência de dados)
* **PostgreSQL** (Banco de dados relacional)
* **Lombok** (Produtividade no código)
* **Maven** (Gerenciamento de dependências)

## 🛠️ Funcionalidades
- **Gestão de Times**: Cadastro e listagem de seleções da Copa.
- **Calendário de Jogos**: Cadastro de partidas com data, hora e fase.
- **Sistema de Palpites**: Usuários podem enviar seus palpites para cada jogo.
- **Cálculo Automático de Pontos**:
    - **5 pontos**: Acerto do placar exato.
    - **3 pontos**: Acerto do vencedor ou empate (placar parcial).

## 📋 Como Executar o Projeto
1. Certifique-se de ter o **PostgreSQL** rodando com um banco chamado `bolao_db`.
2. Configure as credenciais no arquivo `src/main/resources/application.properties`.
3. Execute o projeto via IntelliJ IDEA ou terminal:
   ```bash
   ./mvnw spring-boot:run