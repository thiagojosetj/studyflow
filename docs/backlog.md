# Backlog — primeiro marco

Cada item deve representar uma mudança útil e, sempre que possível, caber em até três horas. O commit sugerido somente será usado quando o repositório estiver em estado coerente e verificável.

| ID | Estado | Incremento | Critério de aceite | Commit sugerido |
|---|---|---|---|---|
| SF-001 | Concluído | Registrar escopo | README e escopo descrevem problema, usuários, MVP e itens adiados. | `docs: define StudyFlow MVP scope` |
| SF-002 | Concluído | Registrar decisões | Monorepo, monólito modular e divisão Keycloak/PostgreSQL estão explicados. | `docs: record initial architecture decisions` |
| SF-003 | Concluído | Estruturar repositório | Pastas principais, `.gitignore` e padrões de texto existem. | `chore: initialize repository structure` |
| SF-004 | Concluído | Iniciar backend | Java 21, Spring Boot e Maven Wrapper executam; contexto carrega. | `chore(backend): initialize Spring Boot application` |
| SF-005 | Concluído | Criar política de paginação | Política útil possui testes JUnit para padrão, máximo e entradas inválidas. | `feat(backend): add pagination policy` |
| SF-006 | Concluído | Iniciar frontend | React/Vite executa; lint e build passam. | `chore(frontend): initialize React application` |
| SF-006A | Em validação | Criar CI inicial do backend | Workflow configurado para executar `mvn verify` com Java 21; falta o primeiro run no GitHub. | `chore(ci): add initial backend verification` |
| SF-006B | Em validação | Criar CI inicial do frontend | Workflow configurado para executar `npm ci`, lint e build; falta o primeiro run no GitHub. | `chore(ci): add initial frontend verification` |
| SF-007 | Em validação | Subir PostgreSQL local | Compose possui banco com healthcheck e configuração fictícia; falta executar o healthcheck porque o Docker Desktop local não iniciou. | `chore(dev): add PostgreSQL container` |
| SF-008 | Em validação | Configurar JPA e Flyway | JPA, driver e migration estão configurados; falta executar a migration porque o Docker Desktop local não iniciou. | `feat(backend): configure JPA and Flyway` |
| SF-009 | Concluído | Criar endpoint de saúde | Endpoint público informa disponibilidade sem dados internos. | `feat(backend): add health endpoint` |
| SF-010 | Concluído | Padronizar erros | Validação retorna `ProblemDetail` e erros de campo sem stack trace. | `feat(backend): add global error handling` |
| SF-011 | Concluído | Configurar OpenAPI | Swagger UI documenta o endpoint existente. | `docs(api): configure OpenAPI` |
| SF-011A | Em validação | Introduzir Testcontainers | O teste com PostgreSQL real está implementado e integrado ao `mvn verify`; falta executá-lo porque o Docker Desktop local não iniciou. | `test(backend): validate migrations with PostgreSQL` |

O backlog completo será convertido em issues de forma gradual, evitando dezenas de issues vazias antes do início de cada fase.
