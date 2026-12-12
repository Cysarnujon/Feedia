# FEEDIA — aplicativo Android de inteligência pessoal

> **O Feedia será um APK Android, com interface e experiência próprias para celular. Não é um site, não é uma página web adaptada e não será apenas um WebView empacotado.**

## A proposta do aplicativo

O **Feedia** é uma plataforma de inteligência pessoal criada para ampliar o potencial humano e a capacidade de realizar. Seu elemento central é um **algoritmo orientado ao crescimento individual**, projetado para compreender a evolução de cada pessoa e ajudá-la a descobrir e desenvolver capacidades, conhecimentos e possibilidades que talvez ainda nem saiba que possui.

### O algoritmo de crescimento individual — núcleo do Feedia

O principal mecanismo do Feedia será um algoritmo que aprende continuamente com os interesses, conhecimentos, habilidades, experiências, objetivos, dificuldades e resultados de cada pessoa. Com esse entendimento, ele identifica lacunas, conexões e possibilidades de desenvolvimento e recomenda próximos passos que possam contribuir para a evolução individual.

O objetivo não é simplesmente prever o que a pessoa quer consumir ou mantê-la engajada. É identificar **o que pode ajudá-la a crescer**: novos assuntos para descobrir, conhecimentos para aprofundar, habilidades para desenvolver, experiências para realizar e oportunidades para explorar.

Esse algoritmo deverá:
- Construir gradualmente uma compreensão individual, sem impor um perfil fixo ou limitar o potencial da pessoa.
- Equilibrar interesses conhecidos com descobertas inesperadas e novos campos de conhecimento.
- Identificar conhecimentos, habilidades e experiências que podem ampliar as capacidades da pessoa.
- Recomendar conteúdos, desafios, experiências e projetos considerando o momento e a evolução individual.
- Aprender com resultados reais, feedback e habilidades demonstradas, não apenas com cliques ou tempo de tela.
- Explicar os motivos das recomendações, reconhecer incertezas e permitir que a pessoa corrija sua compreensão.
- Respeitar a autonomia, os objetivos e as escolhas de cada indivíduo.

Os módulos do Feedia — Descobertas, Conhecimento, Biblioteca, Mapas, Laboratório e Realização — funcionarão de forma integrada como instrumentos desse algoritmo. O sistema não deve definir um modelo universal de sucesso: deve ajudar cada pessoa a descobrir e construir seu próprio caminho de desenvolvimento.

A ideia é acompanhar a pessoa em um ciclo contínuo:

1. **Descobrir** — encontrar ideias, assuntos, fatos, conteúdos, conexões e possibilidades.
2. **Compreender** — aprofundar o conhecimento com explicações, exemplos, imagens, vídeos e fontes verificáveis.
3. **Desenvolver** — aprender na prática, experimentar, criar, testar e receber orientação.
4. **Realizar** — transformar conhecimentos e capacidades em projetos, soluções, serviços, produtos e conquistas reais.

**Princípio central:** o Feedia não deve decidir quem a pessoa pode ser. Deve ajudá-la a descobrir o que pode se tornar.

### O que o Feedia pretende oferecer

- **Exploração inteligente:** um feed dividido em Descobertas, Conteúdos e Possibilidades, com busca e recomendações que ampliam horizontes sem estimular rolagem infinita.
- **Conhecimento aprofundado:** páginas completas sobre assuntos, com conexões entre conceitos, referências verificáveis e espaço para perguntas.
- **Biblioteca e mapas de conhecimento:** uma base pessoal organizada por universos e assuntos, com mapas que mostram relações entre conhecimentos.
- **Laboratório de desenvolvimento:** experiências, desafios e projetos práticos. A IA poderá atuar como instrutora, parceira, avaliadora ou orientadora conforme a necessidade.
- **Projetos e realização:** espaço para transformar ideias em etapas, acompanhar a execução e registrar resultados.
- **Inteligência pessoal evolutiva:** compreensão gradual dos interesses, conhecimentos e habilidades demonstradas, sempre permitindo que a pessoa consulte, corrija e controle seus dados.
- **Motor de oportunidades:** identificação de caminhos e oportunidades reais, com apoio para pesquisar, planejar e executar — sem prometer sucesso ou renda.

### Inteligência confiável, não respostas inventadas

A IA pode cometer erros e alucinar. Por isso, o Feedia deverá:
- Mostrar fontes e evidências para informações factuais sempre que possível.
- Diferenciar fatos verificados, interpretações, hipóteses e informações ainda não confirmadas.
- Sinalizar quando não encontrar fontes suficientes ou quando fontes discordarem.
- Nunca inventar citações, links, pesquisas ou resultados.
- Explicar por que uma recomendação foi feita e permitir contestação pelo usuário.
- Pedir confirmação antes de ações externas importantes, financeiras ou irreversíveis.

### Como o aplicativo deverá funcionar

- Aplicativo Android com experiência nativa e navegação pensada para celular.
- Processamento de IA e tarefas pesadas prioritariamente em serviços de nuvem, sem exigir um celular potente.
- Arquitetura preparada para trocar modelos e provedores de IA sem reconstruir todo o aplicativo.
- Agentes especializados coordenados por um núcleo central, quando isso trouxer benefício real.
- Dados pessoais protegidos, com controle, exportação e exclusão pelo usuário.

---

## Estado atual do projeto

**Estado atual: memória pessoal local e feed inicial com 10 conteúdos reais e fontes externas; APK compilado com sucesso. Testes em aparelho real pendentes.**

O conceito do produto e suas principais decisões já foram registrados. A estrutura inicial do aplicativo Android nativo em Kotlin foi criada. O primeiro APK de depuração foi compilado e enviado como artefato pelo GitHub Actions. A memória pessoal editável está implementada com armazenamento local e passou pela compilação do APK no GitHub Actions. O feed Android agora contém uma curadoria inicial de descobertas, conteúdos e desafios baseados em fontes públicas identificadas, com abertura dos artigos originais. A atualização automática, a personalização por IA e a sincronização ainda não existem. O novo APK passou pela compilação, verificação do arquivo e upload de artefato no GitHub Actions. Ainda precisa passar por testes de uso e instalação em aparelho real. A experiência web anterior continua sendo apenas uma referência provisória, não o produto final.

### O que existe no repositório neste momento

- `index.html`, `styles.css` e `app.js`: protótipo web exploratório, com feed demonstrativo, busca local, biblioteca local, perfil e criação simples de projetos.
- `.github/workflows/validate.yml`: workflow que valida os arquivos do protótipo web; ainda não compila um APK.
- `README.md`: proposta do Feedia, decisões de produto, estado real e plano de desenvolvimento.
- `settings.gradle.kts`, `build.gradle.kts`, `gradle.properties` e `app/`: estrutura Android nativa Kotlin, com `applicationId` `com.feedia.app`, `minSdk 24`, `compileSdk 35` e `targetSdk 35`.
- `.github/workflows/android.yml`: compilação do APK de depuração e publicação como artefato `feedia-debug-apk`.

O protótipo web não possui IA conectada, backend, sincronização entre dispositivos ou compilação Android. Seus dados ficam no armazenamento local do navegador. Ele serve apenas como referência temporária de ideias e não define a arquitetura do APK.

## Planejamento e decisões do produto

### 1. Experiência de exploração
- Tela inicial voltada à descoberta, não a um painel cheio de métricas.
- Três categorias separadas: **Descobertas**, **Conteúdos** e **Possibilidades**.
- Busca geral visível.
- Recomendações personalizadas gradualmente, sem questionário obrigatório no primeiro uso.
- Espaço para descobertas inesperadas, além dos interesses já conhecidos.
- Atualizações periódicas e novas descobertas relevantes.
- Evitar rolagem infinita e otimização por engajamento vazio.

### 2. Páginas de conhecimento
- Páginas completas, organizadas como artigos ou capítulos.
- Leitura estruturada e exploração livre por conceitos relacionados.
- Imagens, diagramas, vídeos, exemplos e referências verificáveis.
- Perguntas à IA considerando o conteúdo aberto.
- Opção de salvar conhecimentos na biblioteca.
- Sinalização de incertezas, divergências e falta de evidências.

### 3. Biblioteca e mapas
- Biblioteca inteligente e mapas visuais como duas formas de visualizar a mesma base de conhecimento.
- Organização por universos, assuntos e conhecimentos.
- Mapas individuais por universo e um mapa geral conectando os universos.
- Relações tipadas e explicáveis entre conceitos, não apenas linhas sem significado.
- Conteúdo completo separado do nó visual do mapa.

### 4. Laboratório de desenvolvimento
- Aprendizagem por experimentos, desafios, criação e resolução de problemas.
- A pessoa pode começar por uma ideia própria mesmo sem saber como realizá-la.
- IA adaptativa com quatro papéis: instrutora, parceira, avaliadora e orientadora.
- Registro de tentativas, dificuldades superadas e capacidades demonstradas.
- Avaliação baseada em resultados e prática, não somente no tempo de estudo.

### 5. Projetos e realização
- Laboratório para experimentar e desenvolver.
- Área independente de Projetos para organizar etapas, arquivos, versões, progresso e resultados.
- Transformar ideias em planos executáveis.
- Investigar necessidades, mercados e oportunidades reais com fontes.
- Apoiar a execução de projetos, serviços e produtos.
- Mostrar riscos, custos, esforço e incertezas; nunca prometer sucesso.

### 6. Perfil e inteligência pessoal
- Registrar interesses, conhecimentos, objetivos e experiências gradualmente.
- Distinguir informações declaradas pela pessoa, habilidades demonstradas e hipóteses sugeridas pela IA.
- Hipóteses nunca devem virar rótulos ou limites impostos à pessoa.
- Explicar por que uma sugestão foi feita.
- Permitir consultar, corrigir, editar, exportar e excluir informações pessoais.

### 7. Arquitetura de inteligência
- Direção escolhida: arquitetura híbrida, com núcleo central coordenando agentes especializados.
- Áreas de inteligência previstas: descoberta, conhecimento, desenvolvimento e realização.
- Agentes trabalham em tarefas pequenas, com contexto e permissões delimitados.
- Tarefas longas precisam de filas persistentes, logs, retomada e limites de custo.
- A escolha de modelos, provedores e ferramentas será feita após testes práticos.

---

## Próximas etapas de desenvolvimento

A prioridade agora é construir a base Android correta. As etapas serão concluídas e marcadas somente após implementação e teste.

### Etapa 1 — iniciar o aplicativo Android
- [x] Definir e criar a estrutura nativa Android.
- [x] Configurar projeto Gradle e ambiente de compilação.
- [x] Definir Kotlin nativo e arquitetura inicial baseada em Activity Android.
- [x] Criar tema visual inicial e navegação principal.
- [ ] Gerar e validar o primeiro APK instalável.
- [x] Configurar GitHub Actions para compilar e publicar o APK como artefato.
- [x] Experiência inicial do Explorar: saudação por horário, “Continue de onde parou” (tentativa/projeto), destaque do dia e recomendações acima do feed.
  - [x] Filtros por universo no Explorar (Todos/Ciência e Natureza/Aprendizagem) e busca incluindo universo e conceitos.
  - [x] Persistir onde parou (última aba, categoria e filtro de universo) ao reabrir o app.
  - [x] Busca global no Explorar (todas as categorias ao digitar; recomendações ocultas durante a busca).
- [ ] Testar instalação e abertura em aparelho Android real.

### Etapa 2 — perfil e memória individual
- [x] Criar área de perfil dentro do aplicativo Android.
- [x] Permitir registrar interesses, conhecimentos, habilidades, objetivos, experiências e dificuldades.
- [x] Distinguir informações declaradas, capacidades demonstradas e hipóteses da IA.
- [x] Permitir editar e excluir registros pessoais.
- [x] Persistir os registros localmente no aparelho.
- [x] Validar o build Android após a implementação.
- [ ] Testar inclusão, edição, exclusão e persistência após fechar/reabrir o aplicativo.
- [x] Exportar (JSON via compartilhar) e excluir integralmente os dados pessoais locais, com confirmação, antes de conectar serviços externos.
  - [x] Importar backup JSON no Perfil (substitui com confirmação; a exportação inclui tentativas, úteis e ignoradas).

### Etapa 2B — feed inicial com conteúdo real
- [x] Substituir os cartões genéricos por uma seleção editorial de conteúdos baseados em fontes públicas.
- [x] Preencher as categorias Descobertas, Conteúdos e Possibilidades.
- [x] Exibir a instituição/publicação de origem nos cartões e detalhes.
- [x] Permitir abrir a fonte original no navegador.
- [x] Manter busca e salvamento na biblioteca para os novos itens.
- [x] Validar o novo APK no GitHub Actions.
- [ ] Conferir visualmente no celular leitura, rolagem, busca, abertura de fontes e salvamento.
- [ ] Reavaliar qualidade, diversidade e relevância da curadoria com uso real.
- [ ] Evoluir de curadoria inicial fixa para atualização editorial e, depois, personalização explicável.

### Etapa 3 — backend, conta e sincronização
- [x] Escolher backend e banco de dados (decisão registrada abaixo; implementação continua pendente).
- [ ] Implementar autenticação e sessão.
- [ ] Sincronizar perfil, biblioteca e projetos entre dispositivos.
- [ ] Criar controles de privacidade, exportação e exclusão.
- [ ] Proteger segredos e credenciais no servidor.

### Decisão registrada — backend (Etapa 3)

**Decisão:** manter o Feedia **local-first por ora** (sem backend). Quando a sincronização/feed remoto forem ligados, o backend inicial será **Supabase (Postgres)** no plano Free para protótipo, com caminho de migração para plano Pro ou self-hosted (Docker). Firebase fica como alternativa apenas se a sincronização offline em tempo real virar requisito dominante.

| Opção | Custo inicial (conferido nas páginas oficiais em dez/2026; pode mudar) | Encaixe no Feedia | Riscos |
|---|---|---|---|
| Supabase Free | US$ 0: 500 MB de banco, 1 GB de arquivos, 50 mil usuários ativos/mês, 5 GB de egress; projeto pausa após 1 semana sem atividade; 2 projetos ativos | Postgres relacional para universos/conceitos/relações/projetos/tentativas; Auth, Storage e RLS incluídos; exportação SQL evita lock-in; self-host em Docker depois | Pausa por inatividade no Free; Pro a partir de US$ 25/mês |
| Firebase Spark | US$ 0 sem cartão: Firestore 1 GiB, 50 mil leituras/dia, 20 mil escritas/dia, 10 GiB de egress/mês; vários produtos maiores exigem Blaze (faturável) | SDK Android e sincronização offline maduros; Auth e FCM fáceis | Modelo NoSQL exige desnormalizar o grafo de conhecimento; lock-in; risco de cobrança se o Blaze for mal configurado |
| Self-hosted (VPS/Docker) | Custo mensal do VPS (a cotar na época); não é gratuito | Controle total dos dados (incl. LGPD) e o mesmo Postgres do Supabase, sem pausa | Manutenção, backup e atualizações por conta própria; o notebook local **não** pode ser o servidor 24h |
| Somente local (hoje) | US$ 0 | Privado, offline, já funciona com exportar/importar backup | Sem sincronização, sem conta, sem feed remoto |

**Fases:**
- **Fase 0 (agora):** local-first, sem backend e sem segredos no repositório/APK. Exportar/importar backup JSON continua sendo a portabilidade de emergência.
- **Fase 1 (quando sincronizar):** projeto Supabase Free, Auth por e-mail/link mágico, Postgres com RLS (cada usuário só lê/escreve as próprias linhas; conteúdos curados publicados são legíveis por usuários autenticados), Storage privado para arquivos de projeto, chaves de IA apenas no servidor (Edge Functions/secrets) — nunca no APK.
- **Fase 2 (se custo/pausa virarem problema):** migrar para o Pro ou self-host do mesmo Postgres em VPS com backup agendado testado.

**Esboço de tabelas da Fase 1:** `profile_entries` (usuário, tipo, evidência, texto, criado_em), `saved_items` (usuário, conteúdo), `discoveries` (feed curado no servidor), `knowledge_meta`/`knowledge_relations`, `projects` + `project_steps` + `project_files` (bucket privado) + `project_history`, `lab_attempts` e `feedback` (útil/ignorado). Exclusão integral no servidor = apagar o usuário (cascade) + exportação prévia pelo app.

### Etapa 4 — núcleo de conhecimento confiável
- [x] Modelar universos, assuntos, conceitos, fontes e relações (fundação inicial sobre os 10 conteúdos do feed, com mapa por universo na Biblioteca).
- [x] Registrar origem, data, evidência e confiança das afirmações (fonte/data no detalhe; confiança editorial Alta/Média).
- [ ] Implementar pesquisa e páginas aprofundadas.
- [x] Tratar divergências e informações desatualizadas (base inicial: nota de divergência/limite e de atualização por conteúdo no detalhe; selo “verificar na fonte” quando não há data registrada).
- [x] Permitir perguntas contextualizadas sobre o conteúdo aberto via IA local (Ollama no PC configurável no Perfil; resposta restrita ao conteúdo, com recusa explícita quando a resposta não está nele).

### Etapa 5 — inteligência de descoberta
- [x] Personalização gradual e recomendações explicáveis (base local sem IA: perfil, biblioteca, experimentos e feedback Útil/Ignorar, sempre com o motivo exibido).
- [ ] Curadoria baseada em qualidade, evidência e utilidade, não só popularidade.
  - [x] Sinais iniciais de qualidade/evidência nas recomendações (confiança editorial/fonte primária).
- [x] Identificação de clickbait, superficialidade e promessas enganosas (base inicial: sinais editoriais transparentes por regras — derivado, sem data, fonte antiga e título com promessa forte — no cartão e no detalhe, sem IA).
- [ ] Descobertas inesperadas e diversidade de assuntos.
  - [x] Bônus de descoberta para universo novo na biblioteca quando já há um motivo de relevância.
- [x] Medir utilidade por aprendizagem e aplicação, não por tempo de tela (base inicial: resumo local no Perfil com salvos, úteis, tentativas, progresso de projetos e composição declarada/demonstrada/hipótese do perfil).

### Etapa 6 — laboratório e perfil evolutivo
- [x] Experiências, exercícios e desafios práticos (base inicial: experimentos derivados das Possibilidades, na tela Projetos → Laboratório).
- [x] Papéis de instrutora, parceira, avaliadora e orientadora (base inicial via IA local no Laboratório).
  - [x] Instrutora e avaliadora: botões por tentativa com o conteúdo de referência + a tentativa registrada.
  - [x] Parceira (diálogo sobre a tentativa, com histórico na conversa) e orientadora (próximo passo e risco a vigiar).
- [ ] Registro de tentativas, feedback e evolução demonstrada.
  - [x] Registro inicial de tentativas no Laboratório (texto livre, data e exclusão, locais no aparelho).
  - [x] Feedback inicial da IA local sobre tentativas (instrutora/avaliadora), sem inventar resultados fora da tentativa e do conteúdo de referência.
- [x] Perfil evolutivo com distinção entre fatos e hipóteses (base inicial: registros com data e origem declarada/demonstrada/hipótese + linha do tempo da evolução no Perfil).
- [x] Conexão entre atividades, biblioteca e perfil (base inicial: tentativa do Laboratório pode ser registrada como habilidade demonstrada no perfil, sem duplicar).

### Etapa 7 — projetos e motor de realização
- [ ] Etapas, tarefas, arquivos, versões e histórico.
  - [x] Base inicial: projetos com etapas marcáveis, progresso, data de criação e exclusão (migra projetos antigos só com nome).
  - [x] Arquivos anexados por projeto via seletor do sistema (permissão persistida de leitura, abrir/remover) e histórico de eventos do projeto (criação, etapas e arquivos).
  - [x] Versões de arquivo por projeto: anexos de mesmo nome são identificados como v2, v3… no card, no histórico e na exportação.
- [ ] Transformar ideias em planos executáveis.
  - [x] Gerar etapas com IA local a partir do nome do projeto (confirmação antes de adicionar; sem repetir etapas existentes).
- [ ] Pesquisar oportunidades e necessidades reais com fontes.
- [ ] Apoiar a criação de produtos, serviços e soluções.
- [ ] Confirmação humana e auditoria para ações externas.

### Etapa 8 — agentes e autonomia controlada
- [ ] Núcleo coordenador e agentes especializados.
- [ ] Filas persistentes, retomada, logs e cache.
- [ ] Limites de custo, quotas e prioridades.
- [ ] Trabalho em segundo plano controlado.
- [ ] Aprovação para ações sensíveis ou irreversíveis.

### Etapa 9 — mapas de conhecimento
- [x] Mapas por universo e mapa geral (base inicial: aba Mapa com nós por universo e linhas das relações registradas).
- [ ] Relações tipadas entre conhecimentos.
- [x] Biblioteca e mapas sincronizados na mesma base (mesmos conteúdos/metadados; salvar reflete no mapa).
- [ ] Novas conexões e conteúdos complementares.

---

## Direção técnica — decisões pendentes

- **Plataforma:** Android APK.
- **Aplicativo:** nativo, não um site dentro de WebView.
- **Linguagem:** Kotlin nativo.
- **Identificador do aplicativo:** `com.feedia.app`.
- **Compatibilidade inicial:** minSdk 24; compileSdk/targetSdk 35.
- **Interface:** componentes e navegação próprios para Android.
- **IA:** processamento em nuvem, com camada que permita trocar provedores.
- **Backend e banco:** escolher após comparar custo, segurança e manutenção.
- **Automação:** GitHub Actions para testes e geração do APK.
- **Distribuição:** APK de teste inicialmente; avaliar publicação na Play Store mais adiante.

Não assumir que serviços gratuitos oferecem processamento ilimitado. Custos, quotas, privacidade e limites das APIs precisam ser considerados antes de ativar agentes autônomos.

## Regras de desenvolvimento

1. Trabalhar na branch `main`, salvo decisão explícita em contrário.
2. Auditar o repositório antes de mudanças estruturais.
3. Priorizar o APK Android; não desviar o produto para site ou PWA.
4. Não usar WebView como substituto do aplicativo nativo.
5. Preservar decisões e funcionalidades aprovadas.
6. Implementar em incrementos pequenos e verificáveis.
7. Gerar e testar APKs; não considerar uma tela pronta apenas porque compila.
8. Não declarar uma etapa concluída sem teste correspondente.
9. Não incluir chaves, senhas ou tokens no código ou no README.
10. Atualizar este README com o que foi feito, o que foi testado, limitações e próximas etapas.
11. Ações externas feitas por agentes devem respeitar permissões e confirmação humana.

## Histórico de versões e trabalho

| Versão | Estado | Entrega |
|---|---|---|
| Planejamento | Registrado | Conceito, ciclo do produto, experiência e arquitetura híbrida |
| Protótipo web 0.1 | Provisório, não é o APK | Teste inicial de feed, busca, biblioteca, perfil e projetos no navegador |
| Android 0.1 | Base compilada | Estrutura Kotlin, navegação inicial, busca, categorias, biblioteca local, projetos locais e primeiro APK de depuração gerado pelo Actions |
| Perfil 0.2 | Compilado; testes funcionais pendentes | Memória pessoal local com categorias, origem das informações, edição e exclusão; build Android verde |
| Feed 0.3 | APK compilado; testes funcionais pendentes | 10 itens de curadoria inicial em três categorias, resumos aprofundados e links para fontes externas; sem atualização automática ou IA de recomendação |
| Perfil 0.2.1 | Implementado; teste em aparelho pendente | Exportação dos dados pessoais locais em JSON (perfil, biblioteca e projetos) via compartilhar e exclusão integral com confirmação, na tela Perfil |
| Backup 0.2.2 | Base inicial implementada; teste em aparelho pendente | Exportação completa (inclui tentativas/feedback) e importação de backup JSON com confirmação e resumo de contagens |
| Decisão 3.0 | Registrada; implementação pendente | Backend inicial definido: Supabase/Postgres (Free para protótipo) quando a sincronização for ligada; local-first até lá |
| Editorial 0.5d | Base inicial implementada; teste em aparelho pendente | Sinais de alerta editoriais por regras transparentes no cartão e no detalhe (derivado, sem data, fonte antiga, título com promessa forte) |
| Projetos 0.7d | Base inicial implementada; teste em aparelho pendente | Versões de arquivo por projeto (mesmo nome → v2, v3…) no card, no histórico e na exportação |
| Explorar 1.1 | Base inicial implementada; teste em aparelho pendente | Experiência de entrada do Explorar: saudação por horário, continue de onde parou, destaque do dia e recomendações acima do feed |
| Explorar 1.2 | Base inicial implementada; teste em aparelho pendente | Filtros por universo no Explorar (Todos/Ciência e Natureza/Aprendizagem) e busca incluindo universo/conceitos |
| Explorar 1.3 | Base inicial implementada; teste em aparelho pendente | Persistência da posição no app (aba, categoria e filtro de universo) ao reabrir |
| Explorar 1.4 | Base inicial implementada; teste em aparelho pendente | Busca global no Explorar (todas as categorias, respeitando o filtro de universo; recomendações ocultas durante a busca) |
| Conhecimento 0.4 | Fundação implementada; teste em aparelho pendente | Metadados de universo/conceitos/data/confiança dos 10 itens do feed, relações tipadas entre conteúdos (ex.: mesmo assunto, mesmo método) e mapa por universo na Biblioteca |
| Conhecimento 0.5 | Implementado; teste em aparelho pendente | Página de detalhe do conteúdo (metadados, relações navegáveis, fonte) com pergunta à IA local via Ollama no PC, restrita ao conteúdo aberto |
| Laboratório 0.6 | Base inicial implementada; teste em aparelho pendente | Experimentos práticos a partir das Possibilidades, com registro local de tentativas (texto/data) e exclusão |
| Laboratório 0.6b | Base inicial implementada; teste em aparelho pendente | Papéis de instrutora e avaliadora (IA local sobre a tentativa + conteúdo de referência) por tentativa registrada |
| Projetos 0.7 | Base inicial implementada; teste em aparelho pendente | Projetos estruturados: etapas marcáveis com progresso, data de criação e exclusão (arquivos/versões/histórico ainda pendentes) |
| Projetos 0.7b | Base inicial implementada; teste em aparelho pendente | Arquivos anexados por projeto (seletor do sistema com permissão persistida) e histórico de eventos; versões de arquivo ainda pendentes |
| Projetos 0.7c | Base inicial implementada; teste em aparelho pendente | Gerar etapas com IA local (Ollama no PC) a partir da ideia do projeto, com confirmação antes de adicionar |
| Mapa 0.9 | Base inicial implementada; teste em aparelho pendente | Aba Mapa visual: nós por universo, linhas das relações registradas, toque abre o detalhe; mesma base da Biblioteca |
| Descoberta 0.5 | Base inicial implementada; teste em aparelho pendente | Recomendações locais explicáveis no Explorar (perfil/biblioteca/experimentos/feedback), sem IA nem nuvem |
| Utilidade 0.5c | Base inicial implementada; teste em aparelho pendente | Resumo local de utilidade no Perfil (salvos, úteis, tentativas, progresso de projetos e composição do perfil), sem medir tempo de tela |
| Laboratório 0.6c | Base inicial implementada; teste em aparelho pendente | Conexão Laboratório→Perfil: registrar tentativa como habilidade demonstrada com um toque, sem duplicar |
| Evolução 0.6d | Base inicial implementada; teste em aparelho pendente | Linha do tempo da evolução no Perfil (tentativas, registros com data e eventos de projetos); registros do perfil passam a guardar data de criação |
| Laboratório 0.6e | Base inicial implementada; teste em aparelho pendente | Papéis parceira (diálogo sobre a tentativa) e orientadora (próximo passo/risco) via IA local, além de instrutora/avaliadora |
| Conhecimento 0.5b | Base inicial implementada; teste em aparelho pendente | Notas de divergência/limite e de atualização por conteúdo no detalhe; selo “verificar na fonte” nos cards sem data registrada |

### Último estado conhecido
- O workflow web anterior teve execuções verdes, mas **não compila nem valida um APK**.
- O projeto Android nativo e o workflow de compilação foram adicionados à `main`.
- O primeiro build Android (run `48832938566`) concluiu com sucesso; compilação, verificação do APK e upload do artefato passaram. A validação web (run `48832938576`) também concluiu com sucesso.
- A memória pessoal local foi incluída no commit `fe33474` e o build Android específico (run `48834402551`) concluiu com sucesso; o APK foi verificado e publicado como artefato `feedia-debug-apk`.
- A validação do repositório (run `48834402528`) e a validação após atualização do README (run `48834450489`) também concluíram com sucesso.
- O feed Android foi atualizado no commit `746e39b` (com ajuste de formatação em `62d4980`): 10 itens nas categorias Descobertas, Conteúdos e Possibilidades, com fontes da NASA, USGS e publicações científicas. O build Android `48835694022` concluiu com sucesso e gerou o artefato `feedia-debug-apk` (833.132 bytes).
- Exportação (JSON via compartilhar) e exclusão integral dos dados pessoais locais foram implementadas na tela Perfil (commit `e514038`); o build Android run `48842533466` concluiu com sucesso e gerou o artefato `feedia-debug-apk`. Teste em aparelho real pendente.
- Fundação do conhecimento (Etapa 4 inicial) implementada no commit `1a96417`: metadados de universo/conceitos/data/confiança dos 10 itens, relações tipadas entre conteúdos no detalhe e mapa por universo na Biblioteca; build Android run `48853398709` concluiu com sucesso. Teste em aparelho real pendente.
- Página de detalhe do conteúdo com pergunta à IA local (Ollama no PC, URL/modelo configuráveis no Perfil; padrão `qwen2.5:0.5b`, resposta restrita ao conteúdo) implementada nos commits `1c7396b`/`e166a05`; build Android run `48916092716` concluiu com sucesso. Teste em aparelho real pendente.
- Laboratório inicial (Etapa 6) implementado no commit `066432f`: experimentos derivados das Possibilidades com registro local de tentativas (texto/data) e exclusão, na tela Projetos; build Android run `48918721009` concluiu com sucesso. Teste em aparelho real pendente.
- Projetos estruturados (Etapa 7 inicial) implementados no commit `da07319`: etapas marcáveis com progresso, data de criação e exclusão, com migração dos projetos antigos (só nome); build Android run `48921266545` concluiu com sucesso. Teste em aparelho real pendente.
- Recomendações locais explicáveis (Etapa 5 inicial) implementadas no commit `04bf0ec`: seção no Explorar com motivos por perfil/biblioteca/experimentos/confiança e feedback Útil/Ignorar, sem IA ou nuvem; build Android run `48921600116` concluiu com sucesso. Teste em aparelho real pendente.
- Divergências e atualizações (Etapa 4) implementadas no commit `1474dca`: nota de divergência/limite e de atualização por conteúdo no detalhe e selo “verificar na fonte” nos cards sem data registrada; build Android run `48922179324` concluiu com sucesso. Teste em aparelho real pendente.
- Papéis de instrutora/avaliadora no Laboratório (Etapa 6) implementados no commit `2d1daab`: botões por tentativa via IA local (Ollama no PC), restritos ao conteúdo de referência e ao texto da tentativa; build Android run `48923119714` concluiu com sucesso. Teste em aparelho real pendente.
- Arquivos e histórico por projeto (Etapa 7) implementados no commit `1515abd`: anexar arquivos pelo seletor do sistema com permissão persistida (abrir/remover) e histórico de eventos do projeto; build Android run `48924191105` concluiu com sucesso. Teste em aparelho real pendente.
- Mapa visual do conhecimento (Etapa 9 inicial) implementado no commit `67a8ece`: aba Mapa com nós por universo e linhas das relações registradas (toque abre o detalhe), sobre a mesma base da Biblioteca; build Android run `48924506143` concluiu com sucesso. Teste em aparelho real pendente.
- Gerar etapas com IA local (Etapa 7) implementado nos commits `0ba4481`/`fe6eab2`: botão por projeto pede lista numerada ao Ollama do PC, deduplica contra etapas existentes e só adiciona após confirmação; build Android run `48924998651` concluiu com sucesso. Teste em aparelho real pendente.
- Resumo de utilidade (Etapa 5) implementado no commit `c4c4e80`: seção no Perfil com salvos, úteis, tentativas, progresso de projetos e composição declarada/demonstrada/hipótese do perfil (sem medir tempo de tela); build Android run `48925256742` concluiu com sucesso. Teste em aparelho real pendente.
- Conexão Laboratório→Perfil (Etapa 6) implementada no commit `28bf519`: tentativa registrada como habilidade demonstrada no perfil com um toque, sem duplicar; build Android run `48925508878` concluiu com sucesso. Teste em aparelho real pendente.
- Linha do tempo da evolução (Etapa 6) implementada no commit `fc594cd` (rebasado sobre os commits do ícone do app de `bf6d92b`): registros do perfil com data de criação e linha do tempo misturando perfil, tentativas e eventos de projetos; build Android run `48931186005` concluiu com sucesso. Teste em aparelho real pendente.
- Papéis parceira/orientadora no Laboratório (Etapa 6) implementados no commit `57fd5e2`: diálogo multi-turno sobre a tentativa e orientação de próximo passo via IA local, restritos ao conteúdo de referência e à tentativa; build Android run `48931519434` concluiu com sucesso. Teste em aparelho real pendente.
- Importar backup (Etapa 2) implementado no commit `2242847`: exportação completa (perfil, biblioteca, projetos, tentativas, úteis/ignoradas) e restauração por arquivo JSON no Perfil com confirmação e resumo de contagens; build Android run `48933258113` concluiu com sucesso. Teste em aparelho real pendente.
- Sinais de alerta editorial (Etapa 5) implementados no commit `065b5ae`: regras transparentes (derivado, sem data, fonte ≤2021, título com promessa forte) no cartão e seção Alertas Editoriais no detalhe; build Android run `48936914852` concluiu com sucesso. Teste em aparelho real pendente.
- Versões de arquivo por projeto (Etapa 7) implementadas no commit `0d3afe9`: anexos de mesmo nome identificados como v2, v3… no card, no histórico e na exportação (antigos recebem versão pela ordem); build Android run `48937633404` concluiu com sucesso. Teste em aparelho real pendente.
- Experiência de entrada do Explorar (Etapa 1.1) implementada no commit `73973e3`: saudação por horário, “Continue de onde parou” (última tentativa/projeto ativo), destaque do dia rotativo e recomendações acima do feed; build Android run `48938127932` concluiu com sucesso. Teste em aparelho real pendente.
- Filtros por universo no Explorar (Etapa 1.2) implementados no commit `af26dc2`: chips Todos/Ciência e Natureza/Aprendizagem filtram o feed e a busca passa a incluir universo/conceitos; build Android run `48938496253` concluiu com sucesso. Teste em aparelho real pendente.
- Persistir onde parou (Etapa 1.3) implementado no commit `3a250b7`: última aba, categoria e filtro de universo são restaurados ao reabrir o app (detalhe transitório volta para o Explorar); build Android run `48940249481` concluiu com sucesso. Teste em aparelho real pendente.
- Busca global no Explorar (Etapa 1.4) implementada nos commits `fb64b62`/`70e29b2`: com termo digitado, resultado em todas as categorias (respeitando o filtro de universo), contador de resultados e recomendações ocultas durante a busca; build Android run `48941388732` concluiu com sucesso. Teste em aparelho real pendente.
- Próximo marco: instalar e testar o APK em aparelho Android real.

---

**Feedia — descubra o que você pode se tornar.**
