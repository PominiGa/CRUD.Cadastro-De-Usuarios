# 📌 Cadastro de Usuários – CRUD Básico

Este projeto é um **CRUD básico de usuários** desenvolvido com **Spring Boot**, com foco em boas práticas, organização em camadas e **segurança de senha com criptografia BCrypt**.

---

## 🚀 Funcionalidades

- ✅ Criar usuário
- 🔍 Buscar usuário por email
- ✏️ Atualizar usuário por email
- ❌ Deletar usuário por email
- 🔐 Criptografia de senha com BCrypt
- 🛡️ Senha não exposta nas respostas da API

---

## 🧱 Arquitetura do Projeto

O projeto segue uma arquitetura simples em camadas:

📂 business → regras de negócio (Service)
📂 infrastructure
┣ 📂 entitys → entidades JPA
┣ 📂 repository → repositórios
📂 config → configurações (ex: segurança)
📂 controller → endpoints da API

---

## 🛠️ Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Data JPA
- Spring Security (PasswordEncoder)
- BCrypt
- Lombok
- H2 / MySQL / PostgreSQL (configurável)
- Maven

---

## 📄 Entidade Usuario

```java
Usuario {
  id: Integer
  email: String
  nome: String
  senha: String (criptografada)
}
