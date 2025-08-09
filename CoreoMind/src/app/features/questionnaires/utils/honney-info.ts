export const estilosHonneyInfo: {
  [key: string]: {
    nome: string;
    abreviacao: string;
    descricao: string;
    estrategias: string[];
  };
} = {
  Ativo: {
    nome: 'Estilo Ativo',
    abreviacao: 'Ativo',
    descricao:
      'O estilo ativo caracteriza-se por uma preferência por aprender por meio da prática. Pessoas com esse perfil gostam de experimentar, de se envolver em novas atividades e de aprender fazendo. Elas preferem tarefas dinâmicas, como dinâmicas de grupo, simulações, jogos e discussões. Costumam ser entusiasmadas, impulsivas e abertas a novas experiências, mas às vezes podem se envolver em ações antes de pensar completamente sobre as consequências.',
    estrategias: [
      'Participar de dinâmicas de grupo',
      'Realizar atividades práticas e experimentos',
      'Resolver problemas em equipe',
      'Jogar games educativos',
      'Envolver-se em simulações e dramatizações',
      'Aprender por meio de projetos interativos',
      'Fazer debates e discussões em sala',
      'Testar novas ideias sem medo de errar',
      'Fazer oficinas com uso de materiais concretos',
      'Utilizar atividades gamificadas (quizzes, desafios)',
      'Aprender em ambientes fora da sala tradicional (excursões, visitas técnicas)',
      'Trabalhar com aprendizagem baseada em projetos (PBL)',
      'Criar protótipos e modelos físicos',
      'Participar de atividades em movimento (aprendizagem ativa com corpo)',
      'Gravar vídeos, podcasts ou apresentações criativas sobre o conteúdo',
    ],
  },
  Reflexivo: {
    nome: 'Estilo Reflexivo',
    abreviacao: 'Reflexivo',
    descricao:
      'Já o estilo reflexivo é o oposto do ativo. Os aprendizes reflexivos preferem observar e refletir antes de agir. São cuidadosos, observadores e gostam de analisar diferentes perspectivas antes de tirar conclusões. Valorizam o tempo para pensar, revisar informações e aprender com as experiências dos outros. Por isso, sentem-se mais confortáveis com atividades como leituras, observação de vídeos, anotações e debates em que possam escutar antes de opinar.',
    estrategias: [
      'Fazer anotações detalhadas durante as aulas',
      'Ter tempo para revisar e refletir antes de responder',
      'Participar de rodas de conversa com escuta ativa',
      'Utilizar diários de aprendizagem ou registros reflexivos',
      'Observar apresentações e comportamentos antes de agir',
      'Estudar sozinho em ambientes silenciosos',
      'Ler textos analíticos ou teóricos com calma',
      'Fazer resumos ou mapas mentais depois das aulas',
      'Assistir a vídeos com pausas para reflexão',
      'Refletir sobre feedbacks recebidos',
      'Criar perguntas para guiar o próprio estudo',
      'Realizar autoavaliações periódicas',
      'Comparar diferentes pontos de vista sobre um mesmo tema',
      'Utilizar fichamentos e esquemas conceituais',
      'Fazer análise crítica de casos ou situações apresentadas',
    ],
  },
  Teorico: {
    nome: 'Estilo Teórico',
    abreviacao: 'Teórico',
    descricao:
      'O estilo teórico se caracteriza por uma preferência pela lógica, análise e estrutura. Indivíduos com esse perfil gostam de modelos, teorias, conceitos e raciocínios bem fundamentados. Buscam compreender os princípios por trás das informações e tendem a aprender melhor quando o conteúdo é apresentado de maneira lógica e organizada. São críticos e exigentes com a coerência das ideias, o que os torna excelentes em tarefas que envolvem análise de dados, esquemas, leituras aprofundadas e construções teóricas.',
    estrategias: [
      'Estudar a partir de livros e textos teóricos',
      'Utilizar esquemas, quadros e diagramas conceituais',
      'Aplicar fórmulas e modelos explicativos',
      'Relacionar conceitos com teorias já conhecidas',
      'Analisar argumentos e identificar falácias',
      'Seguir uma sequência lógica no estudo',
      'Fazer perguntas profundas do tipo “por quê?” e “como?”',
      'Utilizar resumos estruturados com introdução, desenvolvimento e conclusão',
      'Criar modelos mentais e analogias para compreender temas complexos',
      'Participar de seminários e palestras conceituais',
      'Escrever textos dissertativos-argumentativos',
      'Debater ideias com foco em fundamentos lógicos',
      'Estudar com base em artigos científicos e textos acadêmicos',
      'Desenvolver teorias próprias ou hipóteses explicativas',
      'Utilizar mapas conceituais hierárquicos',
    ],
  },
  Pragmático: {
    nome: 'Estilo Pragmático',
    abreviacao: 'Pragmático',
    descricao:
      'O estilo pragmático se refere a pessoas que aprendem melhor ao aplicar o que aprendem na prática real. Elas valorizam o uso prático do conhecimento e gostam de saber “para que” serve uma teoria ou conceito. São objetivas, práticas e focadas em resultados. Costumam se engajar mais em situações que envolvam resolução de problemas concretos, estudos de caso, projetos aplicados e atividades que ofereçam soluções para situações do cotidiano.',
    estrategias: [
      'Resolver estudos de caso reais',
      'Participar de projetos voltados para soluções práticas',
      'Aplicar teorias em contextos do cotidiano',
      'Usar tutoriais passo a passo para aplicar conceitos',
      'Trabalhar com simulações de situações reais (ex: empresas júnior, clínicas escola)',
      'Fazer testes práticos de conhecimento',
      'Criar planos de ação ou projetos de intervenção',
      'Estudar por meio de problemas do mundo real',
      'Utilizar softwares e ferramentas práticas de cada área',
      'Aprender com mentorias e oficinas técnicas',
      'Desenvolver protótipos funcionais ou produtos mínimos viáveis',
      'Observar demonstrações e replicá-las',
      'Estudar com roteiros de atividades orientadas',
      'Fazer estágios ou experiências supervisionadas',
      'Medir resultados práticos das próprias ações',
    ],
  },
  Multimodal: {
    nome: 'Multimodal',
    abreviacao: 'M',
    descricao:
      'O estilo multimodal abrange aqueles que não têm uma única preferência dominante, mas sim combinam dois ou mais estilos VARK. Por exemplo, uma pessoa pode aprender bem com recursos visuais e auditivos, ou com leitura e prática. Multimodais tendem a ajustar seu estilo dependendo da situação, do conteúdo ou do objetivo de aprendizagem.<br><br> Pessoas multimodais podem se sentir frustradas quando o ensino é limitado a um único formato e, por isso, beneficiam-se de abordagens integradas, que envolvem múltiplas formas de apresentação do conteúdo. A flexibilidade e a variedade são essenciais para esse perfil.',
    estrategias: [
      'Alternar entre leitura de textos e vídeos explicativos',
      'Fazer resumos com esquemas coloridos e depois explicar em voz alta',
      'Assistir a uma aula, ler sobre o tema e depois aplicar em uma prática',
      'Criar apresentações com imagens, falas e textos',
      'Produzir podcasts com base em resumos escritos',
      'Montar projetos interdisciplinares (leitura, prática, fala e visão)',
      'Participar de grupos de estudo com leitura, debate e escrita',
      'Usar aplicativos educacionais multimídia (áudio, imagem, texto)',
      'Estudar um conteúdo teórico e depois simular na prática',
      'Combinar mapas mentais visuais com resumos escritos',
      'Gravar vídeos explicativos com base em fichamentos',
      'Aplicar o conteúdo em jogos de tabuleiro ou desafios interativos',
      'Fazer dramatizações com roteiro escrito e elementos visuais',
      'Criar um blog ou portfólio digital integrando texto, imagem e áudio',
      'Revisar o mesmo conteúdo de diferentes formas: lendo, ouvindo e praticando',
    ],
  },
};
