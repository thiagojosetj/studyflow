# ADR 0002 — Keycloak e autorização contextual

- **Status:** aceito
- **Data:** 2026-09-02

## Contexto

Um usuário pode ter papéis diferentes em grupos diferentes. Colocar todas essas associações no token produziria JWTs grandes e potencialmente desatualizados.

## Decisão

O Keycloak será responsável por autenticação, credenciais, tokens e pelo papel global `STUDYFLOW_USER`. O PostgreSQL armazenará as associações e os papéis `OWNER`, `ORGANIZER` e `MEMBER` de cada grupo.

O backend vinculará o perfil local pelo claim `sub` e consultará a associação ativa antes de autorizar operações de grupo.

## Consequências

- senhas não entram no banco da aplicação;
- permissões contextuais refletem o estado atual do grupo;
- cada operação protegida precisa validar autenticação e associação;
- testes de autorização podem usar JWTs simulados sem iniciar o Keycloak.

