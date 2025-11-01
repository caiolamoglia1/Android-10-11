# 🧪 Roteiro de Testes e Demonstração - StudyTrack

## 📋 Casos de Teste

### Teste 1: Visualização da Tela Home

**Objetivo:** Verificar se a tela inicial exibe corretamente as sessões

**Passos:**
1. Abra o aplicativo
2. Observe a tela inicial

**Resultado Esperado:**
- ✅ TopAppBar exibe "StudyTrack"
- ✅ Lista com 5 sessões de exemplo
- ✅ Cada card mostra disciplina, data, hora e duração
- ✅ FAB (+) visível no canto inferior direito
- ✅ NavigationBar com "Sessões" selecionado

**Status:** [ ] Passou  [ ] Falhou

---

### Teste 2: Adicionar Nova Sessão com Sucesso

**Objetivo:** Cadastrar uma nova sessão de estudo

**Passos:**
1. Na tela Home, clique no FAB (+)
2. Preencha os campos:
   - Disciplina: "Banco de Dados"
   - Data: (manter padrão)
   - Horário: (manter padrão)
   - Duração: "60"
   - Anotações: "Estudei normalização de dados"
3. Clique em "Salvar Sessão"

**Resultado Esperado:**
- ✅ Retorna para tela Home
- ✅ Nova sessão aparece no topo da lista
- ✅ Dados estão corretos
- ✅ Navegação foi suave

**Status:** [ ] Passou  [ ] Falhou

---

### Teste 3: Validação de Campos Obrigatórios

**Objetivo:** Verificar se o formulário valida campos vazios

**Passos:**
1. Clique no FAB (+)
2. Deixe "Disciplina" vazio
3. Deixe "Duração" vazio
4. Clique em "Salvar Sessão"

**Resultado Esperado:**
- ✅ Campos ficam vermelhos (isError)
- ✅ Mensagem "Campo obrigatório" aparece
- ✅ Não navega para tela Home
- ✅ Dados não são salvos

**Status:** [ ] Passou  [ ] Falhou

---

### Teste 4: Validação de Duração Inválida

**Objetivo:** Verificar se aceita apenas números válidos em Duração

**Passos:**
1. Clique no FAB (+)
2. Preencha Disciplina: "Teste"
3. Digite Duração: "0"
4. Clique em "Salvar"

**Resultado Esperado:**
- ✅ Campo Duração fica vermelho
- ✅ Mensagem "Digite um valor válido"
- ✅ Não salva a sessão

**Status:** [ ] Passou  [ ] Falhou

---

### Teste 5: Navegação para Estatísticas

**Objetivo:** Testar navegação entre telas

**Passos:**
1. Na tela Home, clique em "Estatísticas" na NavigationBar
2. Observe a tela de Estatísticas

**Resultado Esperado:**
- ✅ Navegação é instantânea
- ✅ Tab "Estatísticas" fica selecionada
- ✅ Card de total exibe dados corretos
- ✅ Gráfico de barras aparece

**Status:** [ ] Passou  [ ] Falhou

---

### Teste 6: Cálculo de Estatísticas

**Objetivo:** Verificar cálculos automáticos

**Passos:**
1. Na tela Estatísticas, observe:
   - Total de horas no mês
   - Gráfico de barras
   - Lista de disciplinas

**Resultado Esperado:**
- ✅ Total = soma de todas as sessões
- ✅ Gráfico mostra proporção correta
- ✅ Cada disciplina mostra total correto
- ✅ Contagem de sessões está correta

**Status:** [ ] Passou  [ ] Falhou

---

### Teste 7: Navegação de Retorno

**Objetivo:** Testar botão voltar

**Passos:**
1. Clique no FAB (+)
2. Na tela Nova Sessão, clique no botão "←" (voltar)

**Resultado Esperado:**
- ✅ Retorna para tela Home
- ✅ Dados não são salvos
- ✅ Navegação é suave

**Status:** [ ] Passou  [ ] Falhou

---

### Teste 8: Alternar entre Tabs

**Objetivo:** Testar NavigationBar

**Passos:**
1. Alterne entre "Sessões" e "Estatísticas" várias vezes

**Resultado Esperado:**
- ✅ Navegação é fluida
- ✅ Ícones mudam (filled/outlined)
- ✅ Conteúdo correto em cada tela
- ✅ Sem lag ou travamento

**Status:** [ ] Passou  [ ] Falhou

---

### Teste 9: Tema Escuro

**Objetivo:** Verificar suporte a tema escuro

**Passos:**
1. No Android, ative tema escuro (Configurações > Display > Dark theme)
2. Abra o aplicativo

**Resultado Esperado:**
- ✅ Cores mudam automaticamente
- ✅ Contraste adequado
- ✅ Legibilidade mantida
- ✅ Sem elementos com cor errada

**Status:** [ ] Passou  [ ] Falhou

---

### Teste 10: Responsividade

**Objetivo:** Testar em diferentes tamanhos de tela

**Passos:**
1. Teste em emulador Pixel 5 (normal)
2. Teste em tablet (se disponível)
3. Rotacione a tela (portrait/landscape)

**Resultado Esperado:**
- ✅ Layout se adapta
- ✅ Sem elementos cortados
- ✅ Navegação funciona
- ✅ Texto legível

**Status:** [ ] Passou  [ ] Falhou

---

## 🎬 Roteiro de Demonstração (4 minutos)

### Introdução (30 segundos)

**Fala:**
> "Bom dia/tarde! Apresento o **StudyTrack**, um aplicativo Android moderno desenvolvido com **Jetpack Compose** e **Material Design 3** para ajudar estudantes a gerenciarem seus hábitos de estudo."

**Ação:**
- Mostre a tela inicial do app

---

### Contexto do Problema (30 segundos)

**Fala:**
> "O problema que o StudyTrack resolve é a **falta de visibilidade do progresso nos estudos**. Muitos estudantes não sabem quanto tempo dedicam a cada disciplina, dificultando o planejamento. Com o StudyTrack, eles podem registrar sessões, ver histórico e acompanhar estatísticas."

**Ação:**
- Mostre a lista de sessões
- Destaque os cards com informações

---

### Demonstração Tela 1: Home (1 minuto)

**Fala:**
> "Esta é a **tela principal** onde o estudante vê todas as suas sessões de estudo. Cada card mostra a disciplina, data, horário e duração. Veja como está organizado de forma clara."

**Ação:**
1. Role pela lista
2. Aponte para os elementos: disciplina, data, duração
3. Mostre a NavigationBar

**Fala:**
> "Para adicionar uma nova sessão, basta clicar no botão **FAB** aqui embaixo."

**Ação:**
- Clique no FAB (+)

---

### Demonstração Tela 2: Nova Sessão (1 minuto)

**Fala:**
> "Aqui temos o **formulário de cadastro** com validação de campos. Vou cadastrar uma nova sessão de estudo."

**Ação:**
1. Preencha:
   - Disciplina: "Estruturas de Dados"
   - Duração: "90"
   - Anotações: "Estudei árvores binárias"
2. Clique em "Salvar Sessão"

**Fala:**
> "Os campos obrigatórios são validados automaticamente. Se eu tentar salvar sem preencher, o app mostra um erro."

**Ação:**
- (Se tiver tempo) Mostre validação brevemente

**Fala:**
> "Pronto, sessão salva! Veja que ela já aparece aqui na lista."

**Ação:**
- Mostre a nova sessão no topo

---

### Demonstração Tela 3: Estatísticas (1 minuto)

**Fala:**
> "Agora vou mostrar a **tela de estatísticas**, onde o estudante acompanha seu progresso."

**Ação:**
1. Clique em "Estatísticas" na NavigationBar

**Fala:**
> "Aqui temos um card destacado com o **total de horas estudadas no mês**. Abaixo, um **gráfico visual** mostra a distribuição de tempo por disciplina, e mais embaixo temos um **detalhamento** com número de sessões e tempo total por matéria."

**Ação:**
1. Aponte para o card de total
2. Aponte para o gráfico de barras
3. Role pela lista de disciplinas

---

### Material Design 3 (30 segundos)

**Fala:**
> "O design segue os **padrões do Material Design 3**, com componentes oficiais do Android como **TopAppBar**, **NavigationBar**, **Cards**, **FloatingActionButton**, **OutlinedTextFields** e **Buttons**. Todas as telas seguem a mesma paleta de cores e tipografia, garantindo **consistência visual**."

**Ação:**
- Navegue rapidamente entre telas
- Destaque a consistência

---

### Conclusão (30 segundos)

**Fala:**
> "Recapitulando: o StudyTrack tem **3 telas principais** - lista de sessões, cadastro e estatísticas - todas com **navegação fluida** e **componentes Material 3**. Na **Etapa 2**, vou implementar persistência com **Room**, arquitetura **MVVM** e injeção de dependências com **Hilt**. Obrigado!"

**Ação:**
- Volte para tela Home
- Aguarde perguntas

---

## 💡 Respostas para Perguntas Comuns

### "Os dados são salvos?"

> "Nesta Etapa 1, os dados são salvos em memória durante a execução do app. Na Etapa 2, vou implementar o **Room Database** para persistência permanente no SQLite."

### "Funciona offline?"

> "Sim! O app funciona 100% offline, sem necessidade de internet. Todos os dados são locais."

### "Como é a navegação?"

> "Uso o **Navigation Compose** do Jetpack, que é type-safe e segue as melhores práticas do Android moderno."

### "Por que Jetpack Compose?"

> "Jetpack Compose é a forma moderna e recomendada pelo Google de criar UIs no Android. É declarativa, mais concisa que XML e facilita manutenção."

### "Suporta tema escuro?"

> "Sim! O app suporta automaticamente tema claro e escuro, seguindo as configurações do sistema. No Android 12+, também suporta **Dynamic Color**."

### "É acessível?"

> "Sim! Todos os elementos têm áreas de toque adequadas (48dp), contraste de cores segundo WCAG AA, e suporte a **TalkBack** (leitor de tela)."

---

## 📊 Checklist de Demonstração

**Antes de apresentar:**

- [ ] App compilado sem erros
- [ ] Emulador/dispositivo funcionando
- [ ] Tela em orientação portrait
- [ ] Tema claro ativado (para melhor visualização)
- [ ] App já aberto na tela Home
- [ ] Roteiro impresso ou mentalizado

**Durante apresentação:**

- [ ] Falar com clareza e confiança
- [ ] Mostrar todas as 3 telas
- [ ] Demonstrar navegação
- [ ] Cadastrar pelo menos 1 sessão
- [ ] Mostrar estatísticas
- [ ] Mencionar Material Design 3
- [ ] Explicar próximos passos (Etapa 2)

**Após apresentação:**

- [ ] Responder perguntas
- [ ] Mostrar código (se solicitado)
- [ ] Agradecer

---

## 🎯 Pontos Fortes para Destacar

1. **Interface 100% Jetpack Compose** (sem XML)
2. **Material Design 3** atualizado
3. **Validação de formulário** com feedback visual
4. **Gráfico customizado** com Canvas
5. **Navegação fluida** entre telas
6. **Código bem estruturado** em pacotes
7. **Acessibilidade** contemplada
8. **Documentação completa** (README, guias)
9. **Tema dinâmico** (claro/escuro)
10. **Pronto para Etapa 2** (arquitetura escalável)

---

## 🐛 Se Algo Der Errado

### App não compila
- Respire fundo
- Mostre o código no VS Code
- Explique a arquitetura verbalmente

### App trava ou fecha
- Reinicie o emulador
- Tenha um vídeo gravado como backup

### Esqueceu o roteiro
- Siga o fluxo natural: Home → Cadastro → Estatísticas
- Destaque Material 3 e Compose

---

## ✅ Critérios de Sucesso

**Você terá sucesso se:**

- ✅ Demonstrou as 3 telas funcionando
- ✅ Mostrou navegação entre telas
- ✅ Cadastrou uma sessão com sucesso
- ✅ Explicou o problema que o app resolve
- ✅ Mencionou Material Design 3 e Jetpack Compose
- ✅ Respondeu perguntas com segurança

---

**Você está preparado! Confiança e boa apresentação! 🚀📱**
