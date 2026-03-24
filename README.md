# 💰 Finance

Sistema de controle financeiro desenvolvido para gerenciar receitas, despesas e fornecer uma visão clara da saúde financeira de forma simples, eficiente e escalável.

---

## 📌 Sobre o Projeto

O **Finance** é uma API REST criada com foco em organização financeira e aplicação de boas práticas de desenvolvimento backend. O projeto serve tanto como ferramenta funcional quanto como demonstração de conhecimento em arquitetura e engenharia de software.

### 🎯 Objetivos

* Registrar receitas 💵
* Registrar despesas 💸
* Organizar e categorizar informações financeiras
* Fornecer uma visão clara do saldo e movimentações
* Aplicar boas práticas de desenvolvimento (Clean Code e arquitetura em camadas)

---

## 🚀 Funcionalidades

* ✔️ Cadastro de receitas e despesas
* ✔️ Listagem de transações financeiras
* ✔️ Categorização de lançamentos
* ✔️ Cálculo automático de saldo
* ✔️ Validações de dados de entrada
* ✔️ Tratamento global de exceções
* ✔️ Padronização de respostas da API

---

## 🛠️ Tecnologias Utilizadas

* Java
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Lombok
* Maven

---

## 🧠 Arquitetura

O projeto segue uma **arquitetura em camadas**, garantindo separação de responsabilidades e facilidade de manutenção:

* **Controller** → Responsável pela exposição dos endpoints
* **Service** → Contém as regras de negócio
* **Repository** → Camada de acesso a dados
* **DTOs** → Transferência de dados entre camadas
* **Exception Handler** → Tratamento centralizado de erros

---

## 📂 Estrutura do Projeto

```
src/main/java
├── controller
├── service
├── repository
├── dto
├── entity
├── exception
└── config
```

---

## 🔒 Melhorias Futuras

* 🔐 Implementação de autenticação com JWT
* 🏢 Suporte a multi-tenancy
* 📊 Dashboard com relatórios financeiros
* 🐳 Dockerização da aplicação
* ✅ Testes automatizados (JUnit + Mockito)
* 📈 Monitoramento com Spring Actuator

---

## ▶️ Como Executar o Projeto

1. Clone o repositório:

```bash
git clone https://github.com/DanloxBR/finance
```

2. Configure o banco de dados no `application.properties`

3. Execute a aplicação:

```bash
mvn spring-boot:run
```

4. Acesse a API:

```
http://localhost:8080
```

---



