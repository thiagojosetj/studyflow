import './App.css'

const foundations = [
  {
    title: 'Grupos organizados',
    description: 'Matérias, tarefas, responsáveis e prazos reunidos em um só contexto.',
  },
  {
    title: 'Permissões claras',
    description: 'Cada participante terá ações compatíveis com seu papel dentro do grupo.',
  },
  {
    title: 'Progresso visível',
    description: 'O andamento do plano será calculado a partir de tarefas realmente concluídas.',
  },
]

function App() {
  return (
    <div className="app-shell">
      <header className="topbar">
        <a className="brand" href="#inicio" aria-label="StudyFlow — início">
          <span className="brand-mark" aria-hidden="true">SF</span>
          <span>StudyFlow</span>
        </a>
        <span className="development-label">Em desenvolvimento</span>
      </header>

      <main id="inicio">
        <section className="hero" aria-labelledby="hero-title">
          <div className="hero-copy">
            <p className="eyebrow">Planejamento colaborativo de estudos</p>
            <h1 id="hero-title">Organize seus estudos em equipe.</h1>
            <p className="hero-description">
              O StudyFlow está sendo construído para transformar matérias e tarefas em um plano
              compartilhado, com responsabilidades e permissões bem definidas.
            </p>
          </div>

          <aside className="milestone" aria-labelledby="milestone-title">
            <p className="milestone-kicker">Primeiro marco</p>
            <h2 id="milestone-title">Fundação técnica</h2>
            <ul>
              <li><span className="status-dot status-dot--done" />Backend Spring Boot iniciado</li>
              <li><span className="status-dot status-dot--done" />Testes JUnit em execução</li>
              <li><span className="status-dot" />API e banco em construção</li>
              <li><span className="status-dot" />Autenticação planejada</li>
            </ul>
          </aside>
        </section>

        <section className="foundations" aria-labelledby="foundations-title">
          <div className="section-heading">
            <p className="eyebrow">Escopo do produto</p>
            <h2 id="foundations-title">Uma base simples, com regras reais.</h2>
          </div>

          <div className="foundation-grid">
            {foundations.map((foundation, index) => (
              <article className="foundation-card" key={foundation.title}>
                <span className="card-number" aria-hidden="true">
                  {String(index + 1).padStart(2, '0')}
                </span>
                <h3>{foundation.title}</h3>
                <p>{foundation.description}</p>
              </article>
            ))}
          </div>
        </section>
      </main>

      <footer>
        <p>Projeto pessoal com dados inteiramente fictícios.</p>
        <p>Java · Spring Boot · React · PostgreSQL</p>
      </footer>
    </div>
  )
}

export default App
