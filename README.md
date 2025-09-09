# 🧾 CadastroClientes

Este projeto implementa um sistema de cadastro de clientes em **Java** utilizando **JavaFX**.  
Ele permite cadastrar clientes com nome, telefone e endereço, buscar o endereço automaticamente pelo CEP e exibir todos os clientes cadastrados em uma tabela.

---

## ✨ Funcionalidades

* **Cadastro de Cliente** → Permite inserir clientes com nome, telefone e endereço completo através da interface JavaFX.
* **Busca de Endereço por CEP** → Preenche automaticamente rua, cidade e estado ao informar o CEP.
* **Validação de CEP** → Exibe mensagem de erro se o CEP não existir.
* **Lista de Clientes** → Armazena os clientes em uma lista (`ArrayList`) e exibe em tabela.
* **Limpeza de Campos** → Limpa os campos do formulário após o cadastro.

---

## 📦 Sobre o Projeto

O código contém as seguintes classes principais:

* **Endereco** → Representa o endereço do cliente, com `cep`, `rua`, `numero`, `cidade` e `estado`.
* **Cliente** → Representa o cliente com `codigo` (incremental), `nome`, `telefone` e um objeto `Endereco`.
* **TelaControlador** → Controlador JavaFX que gerencia a interface, busca de CEP e cadastro de clientes.
* **Buscador** → Classe fornecida que permite buscar o endereço pelo CEP (não incluída neste código).

---

## 💻 Exemplo de Uso

O cadastro de clientes é realizado através da interface JavaFX:

1. O usuário digita o **nome**, **telefone** e o **CEP**.
2. Clica no botão **Buscar** para preencher automaticamente os campos de endereço (rua, cidade, estado).
3. Clica em **Cadastrar** para adicionar o cliente à lista.
4. A tabela é atualizada automaticamente com os novos clientes.

---

## ⚙️ Estrutura das Operações

### 1️⃣ Cadastro de Cliente
* O usuário preenche o formulário na interface JavaFX.
* O cadastro cria um novo cliente com código incremental e adiciona à lista de clientes.

---

### 2️⃣ Busca de Endereço por CEP
* **Método**: `buscarCep()`
* Consulta o CEP usando a classe `Buscador`.
* Preenche os campos de endereço se o CEP existir, ou mostra mensagem de erro caso contrário.

---

### 3️⃣ Exibição de Clientes
* Todos os clientes cadastrados são exibidos em uma **tabela JavaFX**.
* A tabela mostra **Código**, **Nome**, **Telefone**, **Cidade** e **Estado**.
* Cada novo cliente cadastrado atualiza automaticamente a tabela.

---

### 4️⃣ Limpeza de Campos
* **Método**: `limpar()`
* Limpa todos os campos do formulário para o próximo cadastro.


