# AGENTS.md — StudyFlow

Este arquivo orienta agentes de desenvolvimento que trabalhem neste repositório. Ele se aplica à raiz e a todos os módulos, salvo se um diretório receber futuramente um `AGENTS.md` mais específico.

## Contexto do projeto

- **Nome:** StudyFlow
- **Tipo:** projeto pessoal, fictício e destinado a ser público para estudo e portfólio
- **Produto:** plataforma colaborativa para organizar grupos de estudo, matérias, tarefas e progresso
- **Desenvolvedor:** iniciante/intermediário; explique conceitos novos com clareza técnica
- **Ambiente principal:** Windows, PowerShell, Git Bash e IntelliJ IDEA
- **Repositório planejado:** `https://github.com/thiagojosetj/studyflow`
- **Idioma:** documentação e interface em português; identificadores de código, commits e contrato técnico em inglês

O objetivo é demonstrar competências reais em pequenos incrementos úteis. Não acrescente complexidade, tecnologias ou atividade Git apenas para o projeto parecer mais avançado.

## Regras inegociáveis

1. O StudyFlow deve permanecer totalmente fictício e pessoal.
2. Nunca copiar, adaptar ou expor código, dados, regras internas, nomes, URLs, credenciais, documentos ou qualquer informação proprietária do TST ou de outro ambiente profissional/institucional. Conhecimento técnico genérico pode ser aplicado; material interno não.
3. Nunca versionar senhas reais, tokens, chaves, certificados ou outros segredos.
4. Não criar commits vazios, mudanças artificiais ou código sem propósito para gerar atividade no GitHub.
5. Antes de qualquer push, mostrar branch, remoto, commits e resumo do diff e aguardar aprovação explícita do usuário.
6. Não afirmar que algo foi executado, testado ou validado sem ter feito a verificação correspondente.
7. Preservar alterações preexistentes do usuário. Nunca descartá-las ou incluí-las inadvertidamente.

## Fontes de verdade

Antes de implementar, leia somente o contexto necessário e confirme o estado atual em:

- `README.md` e `docs/` para escopo, arquitetura e backlog;
- `.java-version`, `backend/pom.xml` e Maven Wrapper para Java/backend;
- `.nvmrc`, `frontend/package.json` e `package-lock.json` para frontend;
- `compose.yaml`, `.env.example` e `infra/README.md` para ambiente local;
- `.github/workflows/` para CI;
- código e testes próximos da funcionalidade alterada;
- `git status` e `git branch --show-current` para estado do trabalho.

Não presuma que uma tecnologia planejada já foi implementada. Diferencie claramente o que existe do que ainda está no backlog.

## Stack e arquitetura atuais

### Backend

- Java 21, Spring Boot e Maven Wrapper;
- API REST sob o prefixo `/api/v1`;
- PostgreSQL, Spring Data JPA e Flyway;
- DTOs, Bean Validation e erros HTTP com `ProblemDetail`;
- JUnit, MockMvc e Testcontainers;
- OpenAPI/Swagger.

O backend é um **monólito modular organizado por funcionalidade**. Pacotes como `group`, `membership`, `subject` e `task` podem conter controller, service, repository, entidade e DTO quando necessários. Não crie pastas globais para reunir todos os controllers ou todos os services.

Regras de negócio e transações pertencem aos services. Controllers devem cuidar do contrato HTTP. Entidades JPA não devem ser retornadas diretamente pela API. Repositories devem tratar persistência, não decisões de apresentação.

### Frontend

- React com JavaScript/JSX e Vite;
- interface responsiva e acessível;
- Material UI, TanStack Query e React Router estão planejados, mas só devem ser introduzidos em incrementos que realmente os utilizem.

Organize novas funcionalidades em `src/features`, infraestrutura geral em `src/app` e elementos reutilizáveis em `src/shared`, conforme a arquitetura documentada. Preserve a identidade visual existente e não redesenhe telas fora do escopo solicitado.

### Segurança e infraestrutura planejadas

- Keycloak será o provedor de identidade;
- o frontend será cliente público com Authorization Code + PKCE, sem client secret;
- o backend validará JWT e será a autoridade final de autorização;
- papéis contextuais por grupo ficarão no PostgreSQL;
- Docker Compose atualmente executa somente PostgreSQL;
- Testcontainers usa um PostgreSQL temporário separado nos testes de integração.

Não apresente Keycloak, Dockerização completa, Material UI, React Query ou React Router como concluídos antes de existirem e serem testados.

## Forma de trabalhar

Antes de mudar código:

1. inspecione o Git e os arquivos relacionados;
2. procure implementações semelhantes antes de criar outra abstração;
3. identifique efeitos no contrato HTTP, persistência, segurança, frontend e testes;
4. para tarefas médias ou grandes, mantenha um plano curto e implemente por etapas;
5. não faça perguntas que o próprio repositório possa responder.

Para alterações pequenas e reversíveis dentro de um incremento já solicitado, tome decisões razoáveis e prossiga. Explique depois o que foi feito, por que foi feito e como testar.

Peça aprovação antes de uma decisão que mude materialmente o escopo aprovado, como:

- trocar framework, linguagem, gerenciador de pacotes ou arquitetura principal;
- realizar atualização major com risco de incompatibilidade;
- alterar de forma incompatível contratos públicos da API;
- substituir a estratégia de autenticação/autorização;
- executar operação destrutiva no banco ou em arquivos do usuário;
- configurar deploy ou ambiente de produção não solicitado.

Não use a necessidade de aprovação para interromper mudanças normais e não destrutivas já previstas no backlog aprovado.

## Código e documentação

- Priorize, nesta ordem: correção, clareza, manutenção, consistência, segurança e desempenho relevante.
- Use nomes descritivos em inglês no código para manter consistência com o projeto.
- Evite duplicação, mas não crie abstrações prematuras apenas para eliminar duas linhas semelhantes.
- Funções e classes devem ter responsabilidade clara; tamanho pequeno não é um objetivo isolado.
- Comentários devem explicar motivos, regras ou limitações não óbvias, nunca repetir literalmente o código.
- Não deixe logs de depuração, `console.log`, `System.out.println`, código morto ou TODOs vagos.
- Preserve compatibilidade quando possível e procure todos os usos antes de mudar DTOs, rotas, assinaturas ou componentes compartilhados.
- Atualize documentação quando uma mudança afetar instalação, execução, variáveis, arquitetura ou comportamento visível.
- Mantenha a documentação principal em português e, quando não ficar excessivo, inclua um resumo curto em inglês.

## Banco de dados

- Flyway é a única fonte de mudanças de schema; não faça alterações manuais não rastreáveis.
- Depois que uma migration for compartilhada/aplicada, prefira criar uma nova migration em vez de reescrever seu histórico.
- Use constraints do PostgreSQL para invariantes importantes e valide também as entradas da API.
- IDs públicos usam UUID; prazos usam `LocalDate`; instantes de auditoria usam UTC, salvo decisão documentada em contrário.
- Explique mudanças estruturais relevantes antes de aplicá-las.
- Excluir tabelas/colunas, alterar tipos destrutivamente ou apagar dados exige aprovação explícita.
- Nunca executar comandos em banco de produção; este repositório não depende de um banco de produção.

## Segurança

- Versione apenas exemplos fictícios em `.env.example`; mantenha `.env` local e ignorado.
- Não coloque secrets no frontend. Tudo enviado ao navegador deve ser tratado como público.
- Valide entrada, autenticação e autorização no backend.
- Não exponha stack traces, SQL, tokens, detalhes internos ou dados sensíveis em erros e logs.
- Antes de mudar materialmente a estratégia de autenticação/autorização ou realizar uma alteração sensível fora do incremento já aprovado, explique a abordagem e o impacto e aguarde aprovação explícita. Implementações normais já solicitadas podem prosseguir e ser explicadas na entrega.
- Se encontrar uma vulnerabilidade relevante, informe-a mesmo que a correção fique fora do escopo.

## Dependências

Antes de adicionar uma biblioteca, verifique se uma dependência existente ou a própria plataforma já resolve o problema. Adicione somente quando houver benefício claro e explique dependências estruturais.

- No frontend, use npm e preserve `package-lock.json`.
- No backend, use o Maven Wrapper.
- Não atualize todas as dependências apenas porque há versões novas.
- Atualização major ou troca de biblioteca estrutural exige análise de compatibilidade e aprovação.

## Testes e validação

Testes fazem parte do incremento. Para bugs, quando possível, siga: reproduzir → identificar causa → criar teste de regressão → corrigir → executar novamente.

Comandos atuais:

```powershell
# Backend rápido, sem Docker
Set-Location backend
.\mvnw.cmd test

# Backend completo; exige o engine Docker para Testcontainers
.\mvnw.cmd verify

# Frontend
Set-Location ..\frontend
npm ci
npm run lint
npm run build

# Configuração do ambiente local
Set-Location ..
docker compose config --quiet
```

Execute as verificações proporcionais aos arquivos alterados. Para mudanças compartilhadas ou antes de publicação, prefira a suíte completa. Se uma validação não puder ser executada, diga exatamente qual e por quê.

Antes de concluir, revise `git diff` e `git status`, além de imports, arquivos gerados, logs e mudanças acidentais.

## Git e GitHub

Identidade esperada neste repositório:

```text
user.name=Thiago Jose
user.email=thiago18122003@gmail.com
```

Antes de iniciar alterações relevantes em um repositório com remoto configurado:

1. verifique o estado do repositório com `git status`;
2. confirme a branch atual com `git branch --show-current`;
3. execute `git fetch` para atualizar as referências remotas sem modificar o working tree;
4. verifique se `origin/main` possui commits que ainda não estão presentes na branch atual;
5. se houver atualizações relevantes na `origin/main`, informe o usuário antes de integrar qualquer alteração.

Não faça merge ou rebase da `main` automaticamente para atualizar a branch atual. Caso a integração seja recomendada, explique a situação e aguarde autorização.

Antes de commitar, confirme a identidade e revise o diff. Separe commits por unidade lógica real e use Conventional Commits em inglês, seguindo o histórico existente:

```text
feat: ...
fix: ...
test: ...
docs: ...
refactor: ...
chore: ...
```

Um escopo opcional pode ser usado, como `feat(backend): ...`.

Não crie commits apenas porque uma sessão terminou. Dentro de uma implementação já solicitada, commits podem ser criados quando representarem unidades lógicas reais, coerentes e verificadas. Antes de qualquer push, aguarde aprovação explícita.

Não criar ou trocar branch, fazer merge/rebase, restaurar arquivos, limpar arquivos não rastreados ou reescrever histórico sem explicar a necessidade. São proibidos por padrão:

```text
git reset --hard
git clean -fd
git checkout -- .
git restore .
git push --force
git push --force-with-lease
```

Antes do push, apresente:

- branch atual;
- remoto e URL de destino;
- commits que serão enviados;
- resumo dos arquivos alterados;
- testes executados e resultado.

Só então aguarde aprovação explícita e faça o push normal, sem force.

## Comunicação da entrega

Ao concluir uma tarefa relevante, informe de forma clara:

1. resultado e motivo da mudança;
2. principais arquivos modificados;
3. comandos e cenários executados;
4. o que passou, falhou ou não pôde ser validado;
5. limitações honestas e próximo incremento útil.

Explique termos importantes de forma breve — por exemplo, uma migration é um arquivo versionado que registra uma alteração de schema — sem transformar toda resposta em uma aula desconectada da tarefa.
