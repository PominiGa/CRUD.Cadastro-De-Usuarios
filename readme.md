# 📌 Cadastro de Usuários – API com Spring Boot + JWT

Este projeto é uma **API REST para cadastro e autenticação de usuários**, desenvolvida com **Spring Boot**, seguindo **boas práticas**, separação em camadas, uso de **DTOs** e **segurança com criptografia de senha (BCrypt) e autenticação via JWT**.

---

## 🚀 Funcionalidades

### 👤 Usuário
- ✅ Criar usuário
- 🔍 Buscar usuário por email
- ✏️ Atualizar usuário por email
- ❌ Deletar usuário por email
- 🔐 Senhas criptografadas com BCrypt
- 🛡️ Senha nunca exposta nas respostas da API

### 🔑 Autenticação
- ✅ Login com email e senha
- 🔐 Geração de token JWT
- 🧾 Validação de credenciais com BCrypt
- 🚫 Endpoints protegidos com Spring Security

---

## 🧱 Arquitetura do Projeto

O projeto segue uma arquitetura em camadas, facilitando manutenção e evolução:

📂 business → regras de negócio (Service)
📂 controller → endpoints da API
📂 dto → objetos de transferência de dados
📂 infrastructure
┣ 📂 entitys → entidades JPA
┣ 📂 repository → repositórios
📂 security → JWT, filtros e serviços de segurança
📂 config → configurações (Security, Beans)


---

## 🛠️ Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT (JSON Web Token)
- BCrypt
- Lombok
- Maven
- Banco de dados configurável:
  - H2
  - MySQL
  - PostgreSQL

---

## 📄 Entidade Usuario

```java
Usuario {
  id: Integer
  email: String
  nome: String
  senha: String (criptografada)
}

📌 Endpoints Principais
🔹 Criar usuário

POST /usuario

{
  "email": "usuario@email.com",
  "nome": "Gabriel",
  "senha": "123456"
}

🔹 Buscar usuário por email

GET /usuario?email=usuario@email.com

🔹 Atualizar usuário

PUT /usuario?email=usuario@email.com

{
  "nome": "Novo Nome"
}

🔹 Atualizar senha

PUT /usuario/senha?email=usuario@email.com

{
  "senhaAtual": "123456",
  "novaSenha": "novaSenha123"
}

🔹 Login

POST /auth/login

{
  "email": "usuario@email.com",
  "senha": "123456"
}