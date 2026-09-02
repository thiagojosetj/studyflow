# Infraestrutura local

O `compose.yaml` da raiz cresce junto com o projeto. Neste incremento ele contém somente o PostgreSQL; Keycloak, backend e frontend entrarão quando cada integração puder ser validada.

## PostgreSQL

1. Copie `.env.example` para `.env`.
2. Ajuste os valores apenas se alguma porta local estiver ocupada.
3. Inicie o banco:

```bash
docker compose up -d postgres
```

Verifique o healthcheck:

```bash
docker compose ps
```

Encerre os containers sem apagar o volume:

```bash
docker compose down
```

Para apagar o volume de desenvolvimento, use `docker compose down --volumes` conscientemente. Essa operação remove os dados locais do StudyFlow.

As credenciais do exemplo são públicas, fictícias e adequadas somente para desenvolvimento local. Ambientes reais deverão receber segredos por um mecanismo externo ao repositório.
