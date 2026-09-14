# StudyFlow

> Plataforma full stack para organização colaborativa de estudos, com grupos, matérias, tarefas, progresso e permissões contextuais.

**Status: fundação técnica — pausado.** O que existe hoje é a base do projeto: endpoint de health, tratamento de erros com ProblemDetail, migrations com Flyway, testes de integração com Testcontainers e uma página React inicial. Autenticação, grupos, matérias e tarefas ainda não foram implementados.

## Visão geral

O StudyFlow ajuda grupos de estudo a organizar matérias, distribuir tarefas e acompanhar o progresso em um único lugar. O projeto foi criado para praticar e demonstrar desenvolvimento backend Java e full stack com regras de negócio, segurança e testes automatizados.

Um usuário poderá ser proprietário em um grupo, organizador em outro e membro em um terceiro. A identidade será gerenciada pelo Keycloak; as permissões específicas de cada grupo ficarão no PostgreSQL.

> **English summary:** StudyFlow is a planned collaborative study platform (Java, Spring Boot, PostgreSQL, React). Current state, paused: technical foundation only — health endpoint, ProblemDetail error handling, Flyway migrations, Testcontainers integration tests and a static React page. Planned: Keycloak authentication, groups, subjects and tasks with contextual authorization.

## Escopo do MVP

- autenticação com Keycloak e JWT;
- perfis locais vinculados ao claim `sub`;
- grupos e participantes com os papéis `OWNER`, `ORGANIZER` e `MEMBER`;
- matérias e tarefas com prioridade, responsável, prazo e status;
- filtros, paginação e resumo de progresso;
- interface responsiva com estados de carregamento, vazio e erro;
- documentação OpenAPI, testes automatizados, Docker Compose e CI.

Chat, notificações, anexos, gamificação, microsserviços e integrações externas não fazem parte do primeiro MVP.

## Tecnologias planejadas

### Backend

- Java 21 e Spring Boot 4.1.1;
- Spring Web, Validation, Data JPA, Security e OAuth2 Resource Server;
- PostgreSQL e Flyway;
- JUnit, Mockito, MockMvc e Testcontainers;
- springdoc OpenAPI e Maven Wrapper.

### Frontend

- React 19 e Vite 8 com JavaScript;
- Material UI;
- TanStack Query;
- React Router;
- integração com Keycloak usando Authorization Code e PKCE.

### Infraestrutura

- Docker Compose;
- GitHub Actions;
- monorepositório com backend e frontend independentes.

## Estrutura

```text
studyflow/
├── backend/              # API Spring Boot
├── frontend/             # SPA React
├── infra/                # PostgreSQL para desenvolvimento (Keycloak planejado)
├── docs/                 # Escopo e decisões técnicas
└── .github/workflows/    # Integração contínua
```

O backend será um monólito modular organizado por funcionalidade. Consulte [a arquitetura](docs/architecture.md), [as decisões registradas](docs/decisions/) e [o guia detalhado de desenvolvimento local](docs/local-development.md).

## Execução

### Backend

Pré-requisito: Java 21. O Maven é baixado pelo wrapper do próprio projeto.

No Linux ou macOS:

```bash
cd backend
./mvnw test
```

No Windows PowerShell:

```powershell
cd backend
.\mvnw.cmd test
```

Com o PostgreSQL local saudável, a API poderá ser iniciada com:

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

Com a API em execução:

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- contrato OpenAPI: `http://localhost:8080/v3/api-docs`
- saúde da API: `http://localhost:8080/api/v1/health`

### Frontend

Pré-requisito: Node.js 22.22 ou superior. Node 24 é a versão recomendada no arquivo `.nvmrc`.

```bash
cd frontend
npm ci
npm run dev
```

Verificações locais:

```bash
npm run lint
npm run build
```

A stack local está definida no `compose.yaml`. Um clone limpo depende somente de Git, Java 21, Node compatível e, para a stack completa, Docker.

Para abrir o monorepositório no IntelliJ IDEA, usar as configurações compartilhadas da pasta `.run` e entender cada forma de teste, siga [o guia de desenvolvimento local](docs/local-development.md).

### PostgreSQL local

Com o Docker em execução, copie `.env.example` para `.env` e inicie o banco:

```bash
docker compose up -d postgres
docker compose ps
```

Detalhes e comandos de encerramento estão em [infra/README.md](infra/README.md).

### Testes do backend

Os testes rápidos não exigem Docker:

```bash
cd backend
./mvnw test
```

O ciclo completo executa também os testes de integração com PostgreSQL real e, por isso, exige Docker:

```bash
./mvnw verify
```

No Windows PowerShell, use `.\mvnw.cmd verify`.

## Progresso inicial

O primeiro marco e seus critérios de aceite estão em [docs/backlog.md](docs/backlog.md). Nenhum commit será criado apenas para simular atividade: cada alteração deve entregar documentação, comportamento, teste ou infraestrutura útil.

## Dados e segurança

Este é um projeto pessoal e inteiramente fictício. Ele não utiliza código, regras, dados, URLs, credenciais ou qualquer informação de sistemas profissionais ou institucionais.

- senhas não serão armazenadas pela aplicação;
- segredos e tokens não serão versionados;
- o frontend será cliente público com PKCE e sem client secret;
- permissões serão verificadas no backend;
- exemplos e screenshots utilizarão somente dados fictícios.
