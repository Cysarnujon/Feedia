# Feedia

> Uma plataforma de inteligência pessoal que conecta descoberta, conhecimento, aprendizagem, desenvolvimento e realização — ajudando cada pessoa a descobrir capacidades e possibilidades que ainda não sabe que possui.

**Princípio do produto:** a plataforma não deve decidir quem a pessoa pode ser. Deve ajudá-la a descobrir o que pode se tornar.

- **Repositório:** https://github.com/Cysarnujon/Feedia
- **Branch principal:** `main`
- **Estado atual:** protótipo web inicial (v0.1)
- **Idioma da interface:** português brasileiro

---

## 1. Visão do produto

Feedia não é apenas um chatbot, feed de notícias, curso online ou gerenciador de tarefas. É uma plataforma de inteligência pessoal que acompanha uma trajetória: descobrir algo, compreender, desenvolver capacidade e transformar essa capacidade em realizações concretas.

O produto deve ajudar a pessoa a:

- Alcançar objetivos que já possui.
- Descobrir interesses, capacidades e possibilidades ainda não exploradas.
- Conectar assuntos de universos diferentes.
- Transformar curiosidade em conhecimento e conhecimento em prática.
- Aprender por experiências, desafios e projetos.
- Identificar oportunidades reais e ajudar a executá-las, sem prometer resultados.
- Construir uma compreensão evolutiva da própria trajetória, sempre sob controle da pessoa.

### Ciclo central

1. **Descobrir** — encontrar ideias, assuntos, conteúdos, conexões e possibilidades.
2. **Compreender** — aprofundar conhecimentos com explicações, exemplos e fontes verificáveis.
3. **Desenvolver** — aprender experimentando, criando, testando e recebendo feedback.
4. **Realizar** — transformar capacidades e ideias em projetos, serviços, produtos ou outras conquistas.

## 2. Princípios e decisões já definidos

### Experiência de exploração
- A tela inicial é um espaço de exploração, não um painel carregado de métricas.
- O feed deve ampliar horizontes, sem virar rolagem infinita ou otimização por engajamento vazio.
- Três categorias separadas: **Descobertas**, **Conteúdos** e **Possibilidades**.
- Busca geral visível.
- Personalização gradual a partir das interações, sem questionário obrigatório no início.
- Reservar espaço para descobertas inesperadas, além dos interesses já conhecidos.
- Combinar descobertas periódicas com atualizações relevantes encontradas pela inteligência.

### Páginas de conhecimento
- Conteúdo aprofundado, organizado como artigo ou capítulo.
- Navegação livre por conceitos e relações.
- Futuramente: imagens, diagramas, vídeos, exemplos, referências, perguntas contextualizadas e opção de salvar.
- Mostrar incertezas e falta de evidências; nunca inventar fontes.

### Conhecimento e biblioteca
- Biblioteca inteligente e mapas visuais são duas visualizações da mesma base de conhecimento.
- Organização por universos, assuntos e conhecimentos, com conexões que atravessam universos.
- Mapas individuais por universo e um mapa geral de relações.
- Distinguir o conteúdo completo do nó visual.
- Relações devem ter significado e tipo; não basta desenhar linhas entre tópicos.

### Laboratório e aprendizagem
- Laboratório baseado em experimentação, criação e resolução de problemas, não em uma escola tradicional de aulas obrigatórias.
- A pessoa pode começar com uma ideia própria, mesmo sem saber como executá-la.
- A IA poderá alternar entre quatro papéis: instrutora, parceira, avaliadora e orientadora.
- Avaliar resultados e capacidades demonstradas, não apenas tempo de estudo.
- Registrar experiências, dificuldades superadas, habilidades demonstradas e projetos concluídos.

### Projetos e realização
- Laboratório é o espaço de experimentar e desenvolver.
- Projetos é o espaço independente para organizar etapas, arquivos, versões, progresso e resultados.
- A plataforma deve identificar oportunidades e também ajudar a executá-las.
- Ações externas importantes, financeiras, contratuais ou irreversíveis exigirão confirmação explícita.
- Resultados podem ser profissionais, financeiros, pessoais, criativos ou educacionais.
- Apresentar evidências, riscos, custos, esforço e incertezas; não prometer sucesso ou renda.

### Inteligência pessoal e controle
- A plataforma construirá gradualmente um modelo evolutivo da pessoa.
- A pessoa poderá visualizar, editar, corrigir e remover informações.
- A IA poderá sugerir padrões de aprendizagem, interesses relacionados e possíveis talentos, mas como hipóteses investigáveis, nunca como rótulos ou limites.
- Distinguir informação **confirmada pela pessoa**, **demonstrada em atividades**, **inferida como hipótese** e **não verificada**.
- Curiosidade não é prova de habilidade; uma tentativa isolada não define potencial.

### Arquitetura de agentes
- Direção escolhida: **arquitetura híbrida**.
- Um núcleo central coordena agentes especializados.
- Agentes poderão trabalhar individualmente ou em conjunto, compartilhando apenas o contexto necessário.
- Áreas previstas: descoberta, conhecimento, desenvolvimento e realização.
- A escolha final de modelos, provedores, ferramentas e divisão dos agentes depende de protótipos e testes.

## 3. O que já foi implementado

### Versão 0.1 — protótipo local
- [x] Estrutura inicial do aplicativo web responsivo.
- [x] Navegação principal: Explorar, Minha biblioteca, Projetos e Meu potencial.
- [x] Feed com três categorias: Descobertas, Conteúdos e Possibilidades.
- [x] Busca local nos itens demonstrativos.
- [x] Páginas de detalhe para os itens do feed.
- [x] Salvar e remover itens da biblioteca.
- [x] Criar projetos pessoais com título e descrição.
- [x] Editar nome e apresentação do perfil.
- [x] Adicionar interesses, conhecimentos e habilidades manualmente.
- [x] Persistência local pelo armazenamento do navegador (`localStorage`).
- [x] Layout adaptado para telas menores.
- [x] Workflow inicial do GitHub Actions para validar arquivos, referências e sintaxe JavaScript.
- [x] Avisos explícitos de que os conteúdos são demonstrativos e não vêm de uma IA conectada.

### Arquivos atuais
- `index.html` — estrutura e telas.
- `styles.css` — identidade visual e responsividade.
- `app.js` — interações e persistência local.
- `README.md` — visão, decisões, estado e roteiro do produto.

### Limitações conhecidas do protótipo
- Ainda não existe backend, banco de dados, login ou sincronização entre dispositivos.
- Os dados ficam somente no navegador/dispositivo atual; limpar os dados do navegador pode apagá-los.
- O feed contém exemplos fixos; não existe pesquisa automática nem curadoria real.
- Nenhum modelo de IA, agente ou API externa está conectado.
- Perfil e habilidades são preenchidos pela própria pessoa; não há inferência automática.
- Projetos ainda não possuem etapas, arquivos, versões, colaboração ou acompanhamento avançado.
- Não há mapa visual de conhecimento, player de vídeo, notificações ou execução de ações externas.
- A interface inicial precisa de testes reais em navegadores e dispositivos diferentes.

## 4. Próximas etapas

A ordem abaixo é uma proposta de implementação incremental. Cada etapa só deve ser marcada como concluída depois de implementada e testada.

### Etapa 1 — estabilizar a base (próxima)
- [ ] Validar navegação, busca, biblioteca, perfil e criação de projetos.
- [ ] Corrigir erros encontrados em navegadores desktop e celular.
- [ ] Criar testes básicos para as funções principais.
- [ ] Adicionar tratamento para dados locais inválidos e exportação/importação de backup.
- [ ] Preparar publicação inicial do protótipo (GitHub Pages ou hospedagem equivalente).

### Etapa 2 — transformar o protótipo em aplicação persistente
- [ ] Definir backend e banco de dados.
- [ ] Implementar autenticação e sessão.
- [ ] Sincronizar biblioteca, perfil e projetos entre dispositivos.
- [ ] Criar política de privacidade, exportação e exclusão de dados.
- [ ] Não armazenar segredos ou chaves de API no navegador.

### Etapa 3 — núcleo de conhecimento confiável
- [ ] Criar modelo de dados para universos, assuntos, conceitos, fontes e relações.
- [ ] Guardar origem, data, evidência e grau de confiança de cada afirmação.
- [ ] Implementar pesquisa e páginas aprofundadas com referências.
- [ ] Tratar divergências entre fontes e informações desatualizadas.
- [ ] Permitir perguntas sobre o conteúdo aberto.

### Etapa 4 — inteligência de descoberta
- [ ] Criar recomendações explicáveis e personalização gradual.
- [ ] Separar qualidade de conteúdo de popularidade.
- [ ] Detectar clickbait, superficialidade e alegações duvidosas com justificativas.
- [ ] Introduzir descobertas inesperadas e diversidade de assuntos.
- [ ] Medir utilidade por aprendizagem e aplicação, não por tempo de tela.

### Etapa 5 — modelo pessoal evolutivo
- [ ] Registrar interesses, conhecimentos, objetivos e experiências.
- [ ] Separar declarações pessoais, evidências observadas e hipóteses da IA.
- [ ] Mostrar por que cada sugestão foi feita.
- [ ] Permitir correção, contestação, edição e remoção.
- [ ] Criar controles de consentimento e privacidade.

### Etapa 6 — laboratório de desenvolvimento
- [ ] Criar experiências, desafios e exercícios.
- [ ] Implementar os papéis de instrutora, parceira, avaliadora e orientadora.
- [ ] Registrar tentativas, feedback e evolução demonstrada.
- [ ] Conectar atividades à biblioteca e ao modelo pessoal.

### Etapa 7 — projetos e realização
- [ ] Adicionar etapas, tarefas, arquivos, versões e histórico.
- [ ] Transformar ideias em planos executáveis.
- [ ] Pesquisar oportunidades e necessidades reais com fontes.
- [ ] Criar materiais e apoiar execução.
- [ ] Implementar permissões, confirmações e auditoria para ações externas.

### Etapa 8 — agentes e autonomia controlada
- [ ] Implementar o núcleo coordenador e agentes especializados.
- [ ] Usar tarefas pequenas, filas persistentes, retomada e logs.
- [ ] Definir limites de custo, quotas e cache.
- [ ] Permitir trabalho em segundo plano com prioridades configuráveis.
- [ ] Exigir aprovação para ações sensíveis ou irreversíveis.

### Etapa 9 — mapas e expansão do conhecimento
- [ ] Criar mapas por universo e mapa geral.
- [ ] Permitir relações tipadas entre conhecimentos.
- [ ] Sincronizar mapa e biblioteca na mesma base.
- [ ] Mostrar novas conexões e conhecimentos complementares.

## 5. Arquitetura técnica — ainda em avaliação

Direção conceitual:
- Aplicação web responsiva primeiro; avaliar PWA e aplicativo Android posteriormente.
- Backend e banco relacional com suporte a busca semântica quando necessário.
- Camada de serviços para trocar provedores de IA sem reescrever o produto.
- Processamento pesado em nuvem; não depender de LLM grande no notebook do usuário.
- Jobs e filas persistentes para tarefas longas.
- Observabilidade, logs, limites de consumo e testes automatizados.

Nenhuma tecnologia ou fornecedor está definitivamente escolhido. A seleção deve considerar custo total, limites gratuitos, privacidade, portabilidade, manutenção e facilidade de desenvolvimento. Não assumir que APIs gratuitas oferecem processamento ilimitado.

## 6. Regras de desenvolvimento do projeto

1. Trabalhar na branch `main`, salvo decisão explícita em contrário.
2. Auditar os arquivos e o estado do repositório antes de mudanças maiores.
3. Preservar funcionalidades existentes; evitar reescritas desnecessárias.
4. Implementar em incrementos pequenos e verificáveis.
5. Não marcar uma tarefa como concluída sem teste correspondente.
6. Não declarar uma versão pronta enquanto a validação disponível estiver falhando.
7. Não incluir chaves, senhas ou tokens no código ou no README.
8. Documentar decisões, limitações, alterações e próximas tarefas neste README.
9. Priorizar funcionalidade real sobre telas demonstrativas.
10. Toda ação externa executada por agentes deve respeitar permissões e confirmação humana.

## 7. Registro de versões

| Versão | Estado | Entrega |
|---|---|---|
| 0.1 | Implementada; validação automatizada pendente | Primeira experiência web local: exploração, busca, biblioteca, perfil e projetos simples |

### Registro de trabalho
- **Início do projeto:** definição do conceito, ciclo Descobrir → Compreender → Desenvolver → Realizar e arquitetura híbrida.
- **Primeira implementação:** estrutura web responsiva e funcionalidades locais demonstrativas.
- **Validação técnica inicial:** sintaxe de `app.js` conferida; referências de CSS/JS e quatro telas principais conferidas. O workflow do GitHub Actions executou com sucesso (run #2, validação dos arquivos e sintaxe).
- **Próximo marco:** obter uma execução verde do workflow, testar a interface em navegador real, corrigir problemas e preparar publicação acessível.

---

**Feedia — descubra o que você pode se tornar.**
