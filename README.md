# 🔌 BFF — Agendador de Tarefas

BFF (**Back For Frontend**) desenvolvido para atuar como uma camada intermediária entre o cliente e os microsserviços da aplicação Agendador de Tarefas.

O objetivo do BFF é centralizar a comunicação com os serviços Back-End e fornecer ao cliente uma interface de comunicação mais adequada às suas necessidades.

## 🚀 Tecnologias

* Java 17
* Spring Boot
* Spring Cloud
* OpenFeign
* APIs REST
* Gradle
* Docker
* Git

## 🏗️ Arquitetura

O BFF atua entre o cliente e os microsserviços:

```text
              ┌─────────────┐
              │   Cliente   │
              └──────┬──────┘
                     │
                     ▼
              ┌─────────────┐
              │     BFF     │
              └──────┬──────┘
                     │
          ┌──────────┼──────────┐
          ▼          ▼          ▼
      Usuario    Agendador   Notificação
       Service    Service      Service
```

## 📌 Responsabilidades

O BFF é responsável por:

* Receber requisições do cliente
* Encaminhar requisições aos microsserviços responsáveis
* Centralizar determinadas integrações
* Simplificar a comunicação entre cliente e Back-End
* Reduzir o acoplamento do cliente com os microsserviços internos

## 🔄 Comunicação

A comunicação com os microsserviços utiliza APIs REST e **OpenFeign** para realizar chamadas entre serviços.

## ▶️ Como executar

### Pré-requisitos

* Java 17
* Docker
* Docker Compose
* Git

Clone o projeto:

```bash
git clone https://github.com/LiaraFreitas/bff-agendador-tarefas.git
```

Execute a aplicação utilizando sua IDE ou Gradle.

## 🔗 Projeto completo

Este BFF faz parte do projeto **Agendador de Tarefas**:

* [Agendador de Tarefas](https://github.com/LiaraFreitas/agendador-tarefas)
* [Usuario](https://github.com/LiaraFreitas/usuario)
* [Notificação](https://github.com/LiaraFreitas/notificacao)
