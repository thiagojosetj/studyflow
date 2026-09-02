# ADR 0003 — Versões iniciais da plataforma

- **Status:** aceito
- **Data:** 2026-09-02

## Contexto

O projeto precisa utilizar versões estáveis, compatíveis com Java LTS e reproduzíveis na CI. Versões preview, milestone ou snapshot aumentariam o risco sem demonstrar competência relevante para o MVP.

## Decisão

- Java 21 LTS;
- Spring Boot 4.1.1;
- Maven Wrapper gerado pelo Spring Initializr;
- Node.js 22.22 ou superior, com Node 24 recomendado;
- React 19.2.8 e Vite 8.2.2, com versões resolvidas registradas pelo lockfile.

O Spring Boot gerenciará as versões de suas dependências sempre que possível. Dependências do frontend serão instaladas com versão exata no lockfile.

## Consequências

- o backend utiliza a linha estável atual do Spring Boot;
- Java 21 mantém compatibilidade LTS sem exigir a versão mais recente da linguagem;
- o lockfile e os wrappers reduzem diferenças entre máquinas e CI;
- atualizações futuras serão mudanças deliberadas, testadas e documentadas.

## Referências

- [Spring Boot — requisitos do sistema](https://docs.spring.io/spring-boot/system-requirements.html)
- [Spring Boot 4.1.1 — release](https://github.com/spring-projects/spring-boot/releases/tag/v4.1.1)
- [Vite — guia oficial](https://vite.dev/guide/)
