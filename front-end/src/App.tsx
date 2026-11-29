import { useEffect, useRef, useState } from 'react'

const A = '/assets'

type Page = 'home' | 'catalog' | 'tires' | 'handlebars' | 'fairings' | 'help'

type CardData = {
  title: string
  image: string
  alt: string
  page?: Page
}

const catalogCards: CardData[] = [
  { title: 'Pneus', image: '5175d.png', alt: 'Roda e pneu de motocicleta', page: 'tires' },
  { title: 'Guidão', image: '3f793.png', alt: 'Guidão visto pelo piloto', page: 'handlebars' },
  { title: 'Carenagens', image: 'abc4f.png', alt: 'Carenagens coloridas', page: 'fairings' },
]

const tireCards: CardData[] = [
  { title: 'Off-Road', image: 'e8d7e.png', alt: 'Moto off-road levantando terra' },
  { title: 'Street', image: '64538.png', alt: 'Pneu traseiro de moto street' },
  { title: 'Corrida', image: '8cd80.png', alt: 'Pneu de corrida' },
  { title: 'Personalizados- Faixa branca', image: '7259d.png', alt: 'Pneu clássico com faixa branca' },
]

const handlebarCards: CardData[] = [
  { title: 'Seca Sovaco', image: '06eb4.png', alt: 'Guidão alto visto pelo piloto' },
  { title: 'Drag  Bar', image: '5a8b0.png', alt: 'Guidão drag bar' },
  { title: 'Clip On', image: '4e1c7.png', alt: 'Motocicleta com guidão clip on' },
]

const fairingCards: CardData[] = [
  { title: '', image: 'fbaf9.png', alt: 'Moto esportiva vermelha com carenagem' },
  { title: '', image: 'd5172.png', alt: 'Moto trail vermelha' },
  { title: '', image: 'b4fee.png', alt: 'Moto clássica com carenagem frontal' },
]

function Header({
  page,
  navigate,
  onLogin,
}: {
  page: Page
  navigate: (page: Page) => void
  onLogin: () => void
}) {
  return (
    <>
      <header className="site-header">
        <img src={`${A}/f23a6.png`} alt="Atom Customs" className="logo" />
        <div className="brand">ATOM CUSTOMS</div>
      </header>
      <nav className="main-nav" aria-label="Navegação principal">
        <button onClick={() => navigate('home')} aria-current={page === 'home' ? 'page' : undefined}>
          Início
        </button>
        <button onClick={() => navigate('catalog')} aria-current={page === 'catalog' ? 'page' : undefined}>
          Opções de customização
        </button>
        <button onClick={onLogin}>Fazer login</button>
      </nav>
      <div className="nav-accent" />
    </>
  )
}

function BackButton({ navigate }: { navigate: (page: Page) => void }) {
  return (
    <button className="back-button" onClick={() => navigate('catalog')} aria-label="Voltar">
      <img src={`${A}/ef0e9.png`} alt="" />
    </button>
  )
}

function LikeButton({ label }: { label: string }) {
  const [liked, setLiked] = useState(false)
  return (
    <button
      className={`like-button ${liked ? 'liked' : ''}`}
      onClick={() => setLiked(!liked)}
      aria-label={`${liked ? 'Remover curtida de' : 'Curtir'} ${label}`}
      aria-pressed={liked}
    >
      <img src={`${A}/fad28.png`} alt="" />
    </button>
  )
}

function Contact() {
  return (
    <div className="contact">
      <span>Informações de contato:</span>
      <a href="mailto:Contato@AtomCustom.com.br">
        <img src={`${A}/f9d8f.png`} alt="" />
        Contato@AtomCustom.com.br
      </a>
    </div>
  )
}

function Footer({
  navigate,
  topRef,
}: {
  navigate: (page: Page) => void
  topRef: React.RefObject<HTMLDivElement | null>
}) {
  return (
    <>
      <footer>
        <Contact />
        <p>© [2026] [Atom Custom]. Direitos reservados. O uso indevido de materiais deste site resultará em medidas legais.</p>
        <button className="help-button" onClick={() => navigate('help')} aria-label="Ajuda">
          ?
        </button>
      </footer>
      <button
        className="to-top"
        onClick={() => topRef.current?.scrollIntoView({ behavior: 'smooth' })}
        aria-label="Voltar ao topo"
      >
        <img src={`${A}/47a61.png`} alt="" />
      </button>
    </>
  )
}

function Home({ navigate }: { navigate: (page: Page) => void }) {
  return (
    <>
      <section className="intro-panel">
        <h1>Qual o serviço que nós oferecemos?</h1>
        <p>
          Oferecemos uma plataforma intuitiva que permite ao motociclista <strong>visualizar mudanças estéticas</strong> em
          sua moto, <strong>validar a legalidade</strong> das peças e conectar-se diretamente com{' '}
          <strong>fornecedores e oficinas</strong> especializadas.
        </p>
      </section>
      <BackButton navigate={navigate} />
      <section className="story dark">
        <img src={`${A}/94550.png`} alt="Moto custom preta" />
        <div>
          <h2>Sua moto customizada e dentro da lei</h2>
          <h2>Como funciona?</h2>
          <p>
            Muitos motociclistas têm medo de transformar a moto e acabar perdendo o documento ou sendo multados. A verdade
            é que a customização no Brasil é <strong>totalmente legal</strong>, desde que você siga o processo correto junto
            aos órgãos de trânsito.
          </p>
        </div>
      </section>
      <section className="story dark image-second">
        <img src={`${A}/29eb8.png`} alt="Moto custom em uma oficina" />
        <p>
          Antes de colocar a mão na graxa, o primeiro passo é solicitar uma <strong>Autorização Prévia</strong> no DETRAN do
          seu estado. É um pedido simples informando quais modificações você pretende fazer.
        </p>
      </section>
      <section className="story light">
        <p>
          Com a autorização em mãos, é hora da oficina agir! <strong>Dica de ouro:</strong> Guarde todas as notas fiscais das
          peças e do serviço. Elas são a prova da procedência dos componentes e essenciais para a regularização final.
        </p>
      </section>
      <section className="story dark image-second">
        <img src={`${A}/67d80.png`} alt="Moto custom ao pôr do sol" />
        <p>
          Moto pronta? Agora ela precisa passar por uma vistoria em um posto credenciado pelo INMETRO. Se aprovada, você
          recebe o <strong>CSV (Certificado de Segurança Veicular)</strong>.
        </p>
      </section>
      <section className="story light">
        <p>
          O passo final é levar o CSV ao DETRAN para atualizar o documento da sua moto. Pronto! Você tem uma moto exclusiva e
          está 100% livre de problemas em blitze.
        </p>
      </section>
      <section className="atom-help">
        <h2>Como a Atom Custom te ajuda?</h2>
        <p>
          Para facilitar sua vida, nosso site possui o “Selo de Conformidade”. Peças que não alteram as características
          estruturais são marcadas com um ícone verde, enquanto projetos mais complexos já geram automaticamente o checklist
          de documentos que você vai precisar.
        </p>
        <button onClick={() => navigate('catalog')}>Customize Aqui</button>
      </section>
    </>
  )
}

function Catalog({ navigate }: { navigate: (page: Page) => void }) {
  return (
    <>
      <section className="catalog-intro">
        <h1>
          O jeito mais fácil de customizar sua moto: escolha seu estilo, visualize as peças e encontre quem faz, tudo em um
          só lugar.
        </h1>
      </section>
      <BackButton navigate={navigate} />
      <div className="catalog-grid">
        {catalogCards.map((card) => (
          <button key={card.title} className="catalog-card" onClick={() => card.page && navigate(card.page)}>
            <h2>{card.title}</h2>
            <img src={`${A}/${card.image}`} alt={card.alt} />
          </button>
        ))}
      </div>
      <p className="tagline">Atom Custom © 2026 - Transformando máquinas, criando histórias.</p>
    </>
  )
}

function ProductPage({
  kind,
  navigate,
}: {
  kind: 'tires' | 'handlebars' | 'fairings'
  navigate: (page: Page) => void
}) {
  const data = {
    tires: {
      title: 'Base e Grip: Onde o estilo encontra o asfalto.',
      description:
        'Mude o porte da sua moto. Escolha entre o visual robusto do Off-road, a elegância do Faixa Branca ou a performance do Street.',
      cards: tireCards,
      lead: '',
    },
    handlebars: {
      title: 'Domine o Caminho',
      description:
        'Defina sua posição de pilotagem. Do conforto dos guidões Scrambler à agressividade dos Clip-ons (semi-guidões) para um visual esportivo.',
      cards: handlebarCards,
      lead:
        'Guidões de alta qualidade para motos, com resistência, conforto e controle preciso — perfeitos para melhorar desempenho e estilo na pilotagem.',
    },
    fairings: {
      title: 'Esculpa seu Estilo',
      description:
        'Proteção e aerodinâmica. Adicione bolhas clássicas, paralamas curtos ou tampas laterais personalizadas para fechar o design.',
      cards: fairingCards,
      lead:
        'Carenagens resistentes e com encaixe perfeito, ideais para proteger, renovar o visual e garantir melhor desempenho aerodinâmico da sua moto.',
    },
  }[kind]

  return (
    <>
      <section className="product-intro">
        <h1>{data.title}</h1>
        <p>{data.description}</p>
      </section>
      <BackButton navigate={navigate} />
      {data.lead && <p className="product-lead">{data.lead}</p>}
      <div className="product-list">
        {data.cards.map((card, index) => (
          <article className="product-card" key={`${card.image}-${index}`}>
            {card.title && <h2>{card.title}</h2>}
            <img src={`${A}/${card.image}`} alt={card.alt} />
            <LikeButton label={card.title || card.alt} />
          </article>
        ))}
      </div>
    </>
  )
}

function Help({ navigate }: { navigate: (page: Page) => void }) {
  return (
    <section className="help-gallery">
      <h1>Quem está por trás da Atom Custom</h1>
      <img src={`${A}/1d69b.png`} alt="Retrato de integrante da equipe" />
      <img src={`${A}/f3206.png`} alt="Integrante da equipe em uma entrevista de rádio" />
      <img src={`${A}/133d6.png`} alt="Equipe Atom Custom em uma feira" />
      <button className="gallery-back" onClick={() => navigate('home')}>
        <img src={`${A}/ef0e9.png`} alt="" />
        Voltar
      </button>
    </section>
  )
}

export default function App() {
  const [page, setPage] = useState<Page>('home')
  const [loginOpen, setLoginOpen] = useState(false)
  const topRef = useRef<HTMLDivElement>(null)

  const navigate = (next: Page) => {
    setPage(next)
    window.scrollTo({ top: 0, behavior: 'smooth' })
  }

  useEffect(() => {
    const onPopState = () => setPage((history.state?.page as Page) || 'home')
    window.addEventListener('popstate', onPopState)
    return () => window.removeEventListener('popstate', onPopState)
  }, [])

  const navigateWithHistory = (next: Page) => {
    if (next !== page) history.pushState({ page: next }, '', `#${next}`)
    navigate(next)
  }

  return (
    <div ref={topRef} className="app-shell">
      {page !== 'help' && <Header page={page} navigate={navigateWithHistory} onLogin={() => setLoginOpen(true)} />}
      <main>
        {page === 'home' && <Home navigate={navigateWithHistory} />}
        {page === 'catalog' && <Catalog navigate={navigateWithHistory} />}
        {(page === 'tires' || page === 'handlebars' || page === 'fairings') && (
          <ProductPage kind={page} navigate={navigateWithHistory} />
        )}
        {page === 'help' && <Help navigate={navigateWithHistory} />}
      </main>
      {page !== 'help' && <Footer navigate={navigateWithHistory} topRef={topRef} />}
      {loginOpen && (
        <div className="modal-backdrop" role="presentation" onMouseDown={() => setLoginOpen(false)}>
          <section className="login-modal" role="dialog" aria-modal="true" aria-labelledby="login-title" onMouseDown={(e) => e.stopPropagation()}>
            <button className="modal-close" onClick={() => setLoginOpen(false)} aria-label="Fechar">
              ×
            </button>
            <h2 id="login-title">Fazer login</h2>
            <label>
              E-mail
              <input type="email" placeholder="voce@email.com" />
            </label>
            <label>
              Senha
              <input type="password" placeholder="••••••••" />
            </label>
            <button className="login-submit" onClick={() => setLoginOpen(false)}>
              Entrar
            </button>
          </section>
        </div>
      )}
    </div>
  )
}
