# Desenvolvimento local

Este guia mostra como abrir, executar e testar o estado atual do StudyFlow no Windows, com preferência pelo IntelliJ IDEA. Os mesmos comandos funcionam no terminal integrado da IDE.

## O que já pode ser executado

Neste marco, o projeto possui:

- uma API Spring Boot conectada ao PostgreSQL e versionada por migrations do Flyway;
- um endpoint de saúde em `GET /api/v1/health`;
- tratamento global de erros no formato `ProblemDetail`;
- contrato OpenAPI e Swagger UI;
- testes rápidos com JUnit, MockMvc e contexto web;
- testes de integração com Testcontainers e PostgreSQL real;
- uma página React responsiva executada pelo Vite;
- verificações automatizadas de backend e frontend.

Ainda não foram implementados login, Keycloak, usuários, grupos, matérias, tarefas nem a integração da página React com a API. Esses itens permanecem no backlog e não devem ser esperados ao testar este marco.

## Ferramentas necessárias

| Ferramenta | Versão do projeto | Detectada neste computador |
|---|---:|---:|
| IntelliJ IDEA | versão atual com suporte a Java/Maven | 2026.2.1 |
| Java JDK | 21 | 21.0.10 |
| Node.js | 22.22 ou superior | 24.15.0 |
| npm | compatível com o Node | 11.12.1 |
| Docker Desktop | versão atual | 4.89.0 |
| Docker Engine | versão atual | 29.7.2 |

O Maven não precisa ser instalado globalmente: o repositório contém Maven Wrapper e fixa o Maven 3.9.16.

## Para que o Docker serve neste projeto

No estado atual, o Docker tem duas responsabilidades diferentes:

1. **Banco usado durante o desenvolvimento:** `docker compose up -d postgres` cria um PostgreSQL 17 isolado, sempre com a mesma configuração. A API continua executando no IntelliJ; apenas o banco fica em container.
2. **Banco descartável dos testes de integração:** `mvn verify` usa Testcontainers para criar outro PostgreSQL temporário. Ele existe somente durante os testes e não usa o banco do Compose.

Isso evita instalar PostgreSQL diretamente no Windows, reduz diferenças entre computadores e permite testar migrations contra o mesmo tipo de banco usado pela aplicação. O volume nomeado `studyflow-postgres-data` mantém os dados locais mesmo após `docker compose down`.

Docker ainda **não** executa o backend, o frontend ou o Keycloak. Esses incrementos serão adicionados mais adiante, quando houver funcionalidade correspondente para validar.

## Primeira preparação

1. Abra o Docker Desktop pelo menu Iniciar e aguarde o engine ficar disponível.
2. No PowerShell, entre na raiz do repositório.
3. Crie o arquivo local de ambiente sem sobrescrever uma configuração existente:

```powershell
if (-not (Test-Path .env)) { Copy-Item .env.example .env }
```

O `.env` é ignorado pelo Git. Os valores de `.env.example` são fictícios e servem somente para desenvolvimento local.

Confirme as ferramentas:

```powershell
java -version
node --version
npm --version
docker version
docker compose version
```

## Abrir corretamente no IntelliJ IDEA

1. Na tela inicial, escolha **Open**.
2. Selecione a pasta raiz `studyflow`, e não apenas `backend` ou `frontend`.
3. Confirme **Trust Project** se a IDE perguntar.
4. Aguarde a indexação. O `backend/pom.xml` deve ser reconhecido como projeto Maven. Se não for, clique nele com o botão direito e escolha **Add as Maven Project**.
5. Em **File > Project Structure > Project**, escolha o JDK 21. Neste computador ele está em `C:\Program Files\Java\jdk-21.0.10`.
6. Em **Settings > Build, Execution, Deployment > Build Tools > Maven**, selecione **Maven Wrapper** e use o JDK 21 para importação e execução.
7. Em **Settings > Languages & Frameworks > JavaScript Runtime**, confirme o Node instalado em `C:\Program Files\nodejs\node.exe`.

O repositório contém configurações compartilhadas na pasta `.run`. Depois da importação, elas aparecem no seletor ao lado dos botões Run e Debug:

- `Backend - Run`;
- `Backend - Fast tests`;
- `Backend - Full verification`;
- `Frontend - Dev`;
- `Frontend - Lint`;
- `Frontend - Build`.

O IntelliJ instalado neste computador é a distribuição unificada e está no modo gratuito. Esse modo executa Java, Maven, JUnit e scripts npm normalmente. Recursos avançados da interface para Spring e Docker podem exigir a licença educacional gratuita da JetBrains; todos os fluxos necessários abaixo também funcionam no terminal integrado (`Alt+F12`).

## Executar a aplicação

### 1. Iniciar o PostgreSQL

No terminal da raiz do projeto:

```powershell
docker compose up -d postgres
docker compose ps
```

Espere a coluna de saúde indicar `healthy`. Na primeira execução, o Docker pode levar alguns minutos para baixar a imagem.

### 2. Iniciar o backend

No IntelliJ, selecione `Backend - Run` e clique em Run. A alternativa no terminal é:

```powershell
Set-Location backend
.\mvnw.cmd spring-boot:run
```

Quando o log indicar que a aplicação iniciou na porta 8080, confira:

- API: `http://localhost:8080/api/v1/health`;
- Swagger UI: `http://localhost:8080/swagger-ui.html`;
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`.

Teste o endpoint no PowerShell:

```powershell
Invoke-RestMethod http://localhost:8080/api/v1/health
```

O resultado esperado contém `status` igual a `UP`. O Flyway também cria o schema `studyflow` automaticamente na primeira inicialização.

### 3. Iniciar o frontend

Abra outro terminal ou selecione `Frontend - Dev` no IntelliJ. A alternativa no terminal é:

```powershell
Set-Location frontend
npm ci
npm run dev
```

Abra `http://localhost:5173`. Neste marco, a página apresenta o escopo do produto; ela ainda não faz requisições ao backend.

## Executar os testes

### Backend rápido, sem Docker

Selecione `Backend - Fast tests` ou execute:

```powershell
Set-Location backend
.\mvnw.cmd test
```

Esse comando executa os testes JUnit rápidos: política de paginação, controller de saúde, documentação OpenAPI e tratamento de erros. Eles usam objetos isolados ou um contexto web controlado e não iniciam PostgreSQL.

### Backend completo, com Docker

Com o Docker Desktop em execução, selecione `Backend - Full verification` ou execute:

```powershell
Set-Location backend
.\mvnw.cmd verify
```

Além dos testes rápidos, o Maven Failsafe executa os testes `*IT`. O Testcontainers inicia um PostgreSQL 17 temporário, aplica a migration com Flyway e valida o contexto completo, o endpoint de saúde e o contrato OpenAPI. Não é necessário iniciar o serviço `postgres` do Compose para esse comando; apenas o engine do Docker precisa estar ativo.

Um resultado correto termina com `BUILD SUCCESS`. Falha de teste produz `BUILD FAILURE` e deve ser corrigida, nunca ignorada.

### Frontend

Na primeira execução ou após mudança do lockfile:

```powershell
Set-Location frontend
npm ci
```

Depois execute as duas verificações, pelas configurações compartilhadas ou pelo terminal:

```powershell
npm run lint
npm run build
```

`lint` procura problemas estáticos em JavaScript/JSX. `build` confirma que o Vite consegue gerar o pacote de produção em `frontend/dist`. Ainda não há testes automatizados de componentes React; eles serão adicionados em um incremento futuro e isso não é disfarçado pelo projeto.

## Checklist manual do marco atual

Com backend e frontend em execução:

- `GET /api/v1/health` responde HTTP 200 e `{"status":"UP"}`;
- `/swagger-ui.html` abre sem erro e lista o endpoint de saúde;
- `/v3/api-docs` contém o caminho `/api/v1/health`;
- a página em `http://localhost:5173` abre em largura desktop e móvel sem rolagem horizontal;
- uma rota inexistente da API retorna 404, e não 500;
- `mvnw.cmd verify`, `npm run lint` e `npm run build` terminam com sucesso.

Para conferir o 404:

```powershell
curl.exe -i http://localhost:8080/api/v1/rota-inexistente
```

## Encerrar sem perder os dados

Pare backend e frontend com o botão Stop do IntelliJ ou `Ctrl+C` em seus terminais. Na raiz, encerre o banco:

```powershell
docker compose down
```

O volume com os dados permanece. Para remover também o banco local e começar do zero:

```powershell
docker compose down --volumes
```

O segundo comando apaga de forma permanente os dados locais do StudyFlow. Use-o somente quando essa limpeza for desejada.

## Solução de problemas

### Docker não está disponível

Abra o Docker Desktop pelo menu Iniciar, aguarde a indicação de engine ativo e execute:

```powershell
docker info
docker compose ps
```

Se `mvn verify` informar que não encontrou um ambiente Docker válido, o problema é o engine, não os testes JUnit.

### Porta 5432 já está ocupada

Altere `STUDYFLOW_DB_PORT` no `.env`, por exemplo para `5433`. O backend não lê automaticamente o `.env` do Compose; portanto, adicione também esta variável à configuração `Backend - Run` no IntelliJ:

```text
STUDYFLOW_DB_URL=jdbc:postgresql://localhost:5433/studyflow
```

### Porta 8080 ou 5173 já está ocupada

Encerre o processo que usa a porta. Para uma execução temporária do backend, também é possível adicionar `-Dspring-boot.run.arguments=--server.port=8081` à meta Maven. No frontend, execute `npm run dev -- --port 5174`.

### PostgreSQL não fica saudável

Veja os logs sem apagar o volume:

```powershell
docker compose logs postgres
```

Se você alterou usuário, senha ou nome do banco depois que o volume já havia sido criado, esses valores antigos continuam dentro do volume. Somente se puder descartar os dados locais, use `docker compose down --volumes` e inicie novamente.

### Dependências ou importação Maven ficaram desatualizadas

Use **Reload All Maven Projects** na janela Maven. Se precisar confirmar fora da IDE:

```powershell
Set-Location backend
.\mvnw.cmd test
```

### O frontend não encontra pacotes

Não use `npm install` para improvisar versões diferentes. Restaure exatamente o lockfile com:

```powershell
Set-Location frontend
npm ci
```
