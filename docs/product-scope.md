# Escopo do produto

## Problema

Grupos de estudo frequentemente espalham tarefas entre mensagens, planilhas e ferramentas genéricas. Isso dificulta visualizar responsabilidades, prazos, pendências e progresso.

O StudyFlow centraliza esse recorte sem tentar substituir calendários, chats ou plataformas educacionais completas.

## Usuários e papéis

### MEMBER

- consulta grupos, matérias, participantes e tarefas aos quais tem acesso;
- atualiza o status de tarefas atribuídas a ele;
- acompanha prazos e progresso.

### ORGANIZER

- possui as permissões de membro;
- cria e mantém matérias e tarefas;
- atribui tarefas a participantes ativos;
- reabre tarefas concluídas.

### OWNER

- possui as permissões de organizador;
- gerencia participantes e papéis;
- arquiva e restaura o grupo;
- é o único proprietário ativo do grupo no MVP.

## Jornada principal de demonstração

1. O proprietário entra pelo Keycloak e cria um grupo.
2. Um segundo usuário já autenticado é adicionado ao grupo.
3. O proprietário cria uma matéria e uma tarefa atribuída ao membro.
4. O membro avança a tarefa de `TODO` para `IN_PROGRESS` e `DONE`.
5. Uma tentativa de administração sem permissão é recusada pela API.
6. O dashboard passa a mostrar o progresso atualizado.

## Regras centrais

1. Grupo e associação `OWNER` são criados na mesma transação.
2. Cada grupo possui exatamente um proprietário ativo no MVP.
3. Um usuário enxerga apenas grupos dos quais participa.
4. Matéria, criador e responsável da tarefa pertencem ao mesmo grupo.
5. Somente participantes ativos recebem novas tarefas.
6. Um membro altera somente tarefa atribuída a ele.
7. A sequência normal é `TODO -> IN_PROGRESS -> DONE`.
8. Apenas organizador ou proprietário reabre tarefa concluída.
9. Grupo arquivado permanece somente leitura até ser restaurado.
10. Recursos privados de outro grupo respondem `404`; falta de poder dentro do próprio grupo responde `403`.

## Fora do MVP

- chat, notificações e anexos;
- calendário recorrente;
- gamificação;
- integrações externas;
- aplicativo móvel;
- microsserviços e mensageria;
- implantação em Kubernetes ou OpenShift.

