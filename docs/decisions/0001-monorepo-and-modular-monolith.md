# ADR 0001 — Monorepositório e monólito modular

- **Status:** aceito
- **Data:** 2026-09-02

## Contexto

O projeto precisa demonstrar backend e frontend sem adicionar complexidade operacional artificial. As funcionalidades compartilham o mesmo domínio e banco de dados.

## Decisão

Backend, frontend, infraestrutura e documentação permanecerão no mesmo repositório. O backend será uma única aplicação Spring Boot organizada por funcionalidades.

## Consequências

- um clone contém todo o sistema;
- a CI pode validar cada parte separadamente;
- transações entre funcionalidades permanecem simples;
- limites de módulos precisam ser mantidos por organização e testes;
- microserviços não serão introduzidos no MVP.

