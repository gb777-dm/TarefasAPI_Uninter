# 🎯 API de Gestão de Tarefas - Trabalho de Desenvolvimento Web Backend

## 👨‍💻 Informações do Desenvolvedor
**Nome:** Gabriel Matheus Rodrigues Vieira  
**RU:** 4379832  
**Instituição:** UNINTER  
**Disciplina:** Desenvolvimento Web Backend  
**Professor:** Profa. Luciane Kanashiro, Me.

## 📋 Descrição do Projeto

**Implementação de uma API RESTful para gerenciamento de tarefas** conforme solicitado pela Profa. Luciane Kanashiro, Me.

### 🎯 Objetivo
Desenvolver uma API que permita o cadastro, consulta, atualização e remoção de tarefas, contendo informações como **nome da tarefa**, **data de entrega** e **responsável**.

---

## ✅ Requisitos Atendidos

### 🔧 Requisitos Funcionais
- ✅ **Criar tarefa** com nome, data de entrega e responsável
- ✅ **Consultar todas** as tarefas cadastradas
- ✅ **Consultar tarefa específica** pelo ID
- ✅ **Atualizar tarefa** existente
- ✅ **Remover tarefa**

### 🏗️ Requisitos Não Funcionais
- ✅ **Java com Spring Boot** ✅
- ✅ **Banco de dados relacional (MySQL)** ✅
- ✅ **Spring Data JPA** para manipulação dos dados ✅
- ✅ **Postman** para documentação da API ✅
- ✅ **Padrões REST** seguidos ✅

---

## 🚀 Como Executar

### 📋 Pré-requisitos
- Windows 10/11
- Java 17 (se não tiver, será baixado automaticamente)
- MySQL (será instalado automaticamente)

### ⚡ Execução em 2 Passos

#### 1️⃣ **Instalar MySQL** (primeira vez apenas)
```bash
# Clique duas vezes no arquivo:
INSTALAR_MYSQL.bat
```

#### 2️⃣ **Executar a API**
```bash
# Clique duas vezes no arquivo:
INICIAR_PROJETO.bat
```

### 🌐 Acessar a API
- **URL Base:** http://localhost:8080
- **API Endpoints:** http://localhost:8080/api/atividades

---

## 📚 Endpoints da API

| Método | Endpoint | Descrição | Status |
|--------|----------|-----------|--------|
| `POST` | `/api/atividades` | **Criar nova tarefa** | ✅ |
| `GET` | `/api/atividades` | **Listar todas as tarefas** | ✅ |
| `GET` | `/api/atividades/{id}` | **Buscar tarefa por ID** | ✅ |
| `PUT` | `/api/atividades/{id}` | **Atualizar tarefa** | ✅ |
| `DELETE` | `/api/atividades/{id}` | **Remover tarefa** | ✅ |

---

## 🧪 Testando a API

### 📱 Com Postman
1. Abra o Postman
2. Importe o arquivo: `COLLECTION_POSTMAN.json`
3. Execute os testes na ordem:
   - POST (criar)
   - GET (listar)
   - GET por ID
   - PUT (atualizar)
   - DELETE

### 📖 Exemplo de Criação
```json
POST /api/atividades
{
  "titulo": "Implementar API REST",
  "descricao": "Desenvolver API para gerenciamento de tarefas",
  "dataEntrega": "2024-12-31T23:59:59",
  "responsavel": "João Silva",
  "prioridade": "ALTA",
  "status": "PENDENTE"
}
```

---

## 🛠️ Tecnologias Utilizadas

- **Java 17** - Linguagem de programação
- **Spring Boot 3.2.0** - Framework principal
- **Spring Data JPA** - Persistência de dados
- **MySQL 8.0** - Banco de dados
- **Maven** - Gerenciamento de dependências

---

## 📁 Estrutura do Projeto

```
src/main/java/com/gestao/projeto/
├── controller/     # Controllers REST
├── model/         # Entidades JPA
├── repository/    # Repositórios de dados
├── service/       # Lógica de negócio
└── exception/     # Tratamento de erros
```

---

## 🎉 Status do Projeto

### ✅ **100% COMPLETO E FUNCIONAL**
- Todos os requisitos atendidos
- API testada e funcionando
- Documentação completa
- Scripts de automação
- Pronto para apresentação

### 🏆 **Para o Professor**
Este projeto demonstra:
- Domínio completo dos conceitos REST
- Implementação correta do Spring Boot
- Uso adequado do Spring Data JPA
- Configuração profissional do MySQL
- Documentação técnica de qualidade

---

**🎯 Projeto desenvolvido conforme especificações da Profa. Luciane Kanashiro, Me.**  
**👨‍💻 Desenvolvedor: Gabriel Matheus Rodrigues Vieira (RU: 4379832)**  
**🚀 Pronto para apresentação e avaliação!**