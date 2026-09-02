# Arquitetura

## Visão geral

O StudyFlow utiliza um monorepositório e um monólito modular no backend. Essa estrutura mantém a execução simples, mas separa regras por funcionalidade.

```text
React SPA
   |  Bearer JWT
   v
Spring Security -> API Spring Boot -> PostgreSQL
   ^
   | JWKS
Keycloak
```

## Backend

Pacote base: `io.github.thiagojosetj.studyflow`.

```text
profile/
group/
membership/
subject/
task/
security/
shared/
```

Cada módulo pode conter controller, service, repository, entidade e DTO quando esses elementos forem realmente necessários. Regras transacionais ficam em services; entidades JPA nunca serão respostas diretas da API.

Dependências devem apontar para dentro do domínio da funcionalidade, evitando uma divisão horizontal global que concentre todos os controllers ou services em um único pacote.

## Frontend

```text
src/
├── app/          # providers, rotas e layout
├── features/     # auth, groups, members, subjects e tasks
└── shared/       # componentes e infraestrutura reutilizável
```

O TanStack Query gerencia estado remoto. Estado de filtros permanece na URL quando isso melhora navegação e compartilhamento. A interface pode ocultar ações proibidas, mas o backend continua sendo a autoridade de autorização.

## Autenticação e autorização

- Keycloak autentica, gerencia credenciais e emite o JWT.
- Spring Security valida assinatura, emissor, audiência e expiração.
- O claim imutável `sub` vincula a identidade ao perfil local.
- PostgreSQL armazena `OWNER`, `ORGANIZER` e `MEMBER`, pois esses papéis variam por grupo.
- Tokens permanecem em memória no frontend.
- A API será stateless e CORS utilizará uma lista explícita de origens.

## Persistência

- Flyway é a única fonte de mudanças de schema.
- IDs públicos utilizam UUID.
- Prazos utilizam `LocalDate`; instantes de auditoria utilizam UTC.
- Constraints do PostgreSQL reforçam invariantes importantes.
- Testes de integração usam PostgreSQL real com Testcontainers.

## Contrato HTTP

- prefixo `/api/v1`;
- DTOs específicos por operação;
- erros no formato `ProblemDetail`;
- `400` para entrada inválida;
- `401` para autenticação ausente ou inválida;
- `403` para ação não permitida dentro de um grupo conhecido;
- `404` para recurso inexistente ou ocultado;
- `409` para conflitos de regra ou unicidade.

