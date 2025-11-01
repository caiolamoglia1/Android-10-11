# 📚 StudyTrack - Aplicativo de Gerenciamento de Hábitos de Estudo

## 📱 Sobre o Projeto

**StudyTrack** é um aplicativo Android moderno desenvolvido com **Jetpack Compose** e **Material Design 3** que permite aos estudantes registrarem e acompanharem suas sessões de estudo de forma visual e motivadora.

Este projeto foi desenvolvido para a **Etapa 1 da Avaliação Somativa N3** da disciplina de Android Moderno.

### 🎯 Problema Resolvido

Muitos estudantes têm dificuldade em manter consistência nos estudos e visualizar seu progresso ao longo do tempo. O StudyTrack oferece uma forma simples e visual de:
- Registrar sessões de estudo com disciplina, data, horário e duração
- Acompanhar o tempo investido em cada matéria
- Visualizar estatísticas motivadoras de progresso
- Criar o hábito de estudar regularmente

---

## ✨ Funcionalidades

### Tela 1: Home - Lista de Sessões
- ✅ Visualização de todas as sessões de estudo em ordem cronológica
- ✅ Cards com informações de disciplina, data/hora e duração
- ✅ FAB (Floating Action Button) para adicionar nova sessão
- ✅ Navigation Bar para navegar entre Sessões e Estatísticas

### Tela 2: Nova Sessão
- ✅ Formulário completo com validação de campos
- ✅ Campos: Disciplina, Data, Horário, Duração (minutos) e Anotações
- ✅ Botão "Salvar Sessão" com validação
- ✅ Navegação de retorno com TopAppBar

### Tela 3: Estatísticas e Progresso
- ✅ Card destacado com total de horas estudadas no mês
- ✅ Gráfico visual de barras mostrando tempo por disciplina
- ✅ Lista detalhada com resumo por disciplina
- ✅ Cálculo automático de horas e sessões

---

## 🛠️ Tecnologias Utilizadas

### Etapa 1 (Implementação Atual)
- **Kotlin** - Linguagem oficial do Android
- **Jetpack Compose** - UI moderna e declarativa
- **Material Design 3** - Componentes e tema oficial do Google
- **Navigation Compose** - Navegação entre telas
- **State Management** - MutableState para gerenciamento de estado

### Etapa 2 (Próxima Fase)
- **Room Database** - Persistência local de dados
- **ViewModel** - Arquitetura MVVM
- **Hilt** - Injeção de dependências
- **Coroutines** - Programação assíncrona

---

## 📦 Estrutura do Projeto

```
com.studytrack.app/
├── data/
│   ├── StudySession.kt          # Modelo de dados
│   └── StudySessionRepository.kt # Repositório temporário (sem Room)
├── navigation/
│   ├── Screen.kt                # Rotas de navegação
│   └── NavGraph.kt              # Grafo de navegação
├── ui/
│   ├── screens/
│   │   ├── HomeScreen.kt        # Tela principal
│   │   ├── NewSessionScreen.kt  # Tela de cadastro
│   │   └── StatisticsScreen.kt  # Tela de estatísticas
│   └── theme/
│       ├── Color.kt             # Paleta de cores Material 3
│       ├── Type.kt              # Tipografia Material 3
│       └── Theme.kt             # Configuração do tema
└── MainActivity.kt              # Activity principal
```

---

## 🚀 Como Executar no Android Studio

### Pré-requisitos
- Android Studio Hedgehog (2023.1.1) ou superior
- JDK 8 ou superior
- Android SDK 34
- Dispositivo físico ou emulador com Android 7.0 (API 24) ou superior

### Passos para Executar

1. **Clone ou copie os arquivos** para a pasta do seu projeto Android Studio

2. **Abra o projeto** no Android Studio

3. **Sincronize as dependências**:
   - Clique em "Sync Now" quando solicitado
   - Ou vá em `File > Sync Project with Gradle Files`

4. **Execute o aplicativo**:
   - Conecte um dispositivo Android ou inicie um emulador
   - Clique no botão "Run" (▶️) ou pressione `Shift + F10`

5. **Aproveite o app!** 🎉

---

## 🎨 Design - Material Design 3

### Componentes Utilizados
- ✅ **TopAppBar** - Barra superior com título e navegação
- ✅ **NavigationBar** - Barra de navegação inferior
- ✅ **FloatingActionButton** - Botão flutuante para ação primária
- ✅ **Card** (Elevated, Filled, Outlined) - Cards com diferentes elevações
- ✅ **OutlinedTextField** - Campos de texto com borda
- ✅ **Button** - Botões de ação
- ✅ **Icon** - Ícones do Material Icons
- ✅ **LazyColumn** - Lista rolável otimizada

### Paleta de Cores
- **Primary**: Purple (#6750A4)
- **Secondary**: Purple Gray (#625B71)
- **Tertiary**: Rose (#7D5260)
- Suporte completo a **tema claro e escuro**
- **Dynamic Color** (Android 12+)

### Tipografia
- Escala completa do Material 3 (Display, Headline, Title, Body, Label)
- Hierarquia visual clara e consistente

---

## 📊 Dados de Exemplo

O app vem com **5 sessões de exemplo** pré-cadastradas:
- Programação Android (2 sessões)
- Cálculo II
- Química Orgânica
- Física II

Você pode **adicionar novas sessões** usando o botão FAB (+) na tela principal.

---

## 🔄 Fluxo de Navegação

```
HomeScreen (Sessões)
    ↓ [FAB +]
NewSessionScreen → [Salvar] → HomeScreen (atualizada)
    ↓ [Tab Estatísticas]
StatisticsScreen
    ↓ [Tab Sessões]
HomeScreen
```

---

## 🧪 Validações Implementadas

### NewSessionScreen
- ✅ Campo "Disciplina" é obrigatório
- ✅ Campo "Duração" deve ser um número maior que 0
- ✅ Exibição de erros visuais nos campos inválidos
- ✅ Mensagens de erro descritivas

---

## 📱 Responsividade e Acessibilidade

- ✅ Layouts adaptativos para diferentes tamanhos de tela
- ✅ Áreas de toque de no mínimo 48dp
- ✅ Contraste de cores adequado (WCAG AA)
- ✅ Suporte a leitores de tela (TalkBack)
- ✅ Labels descritivos em todos os elementos interativos

---

## 🎓 Próximos Passos (Etapa 2)

### Persistência de Dados
- [ ] Implementar **Room Database** para salvar sessões localmente
- [ ] Criar DAOs e Entities
- [ ] Migrar do Repository atual para Room

### Arquitetura MVVM
- [ ] Criar ViewModels para cada tela
- [ ] Separar lógica de negócio da UI
- [ ] Implementar StateFlow/LiveData

### Injeção de Dependências
- [ ] Configurar **Hilt**
- [ ] Criar módulos de injeção
- [ ] Injetar Repository e ViewModels

### Melhorias de UX
- [ ] Implementar DatePicker e TimePicker reais (Material 3)
- [ ] Adicionar animações de transição
- [ ] Permitir edição e exclusão de sessões
- [ ] Adicionar filtros por disciplina e período
- [ ] Exportar estatísticas em PDF

---

## 📝 Licença

Este projeto foi desenvolvido para fins educacionais como parte da disciplina de Android Moderno.

---

## 👨‍💻 Autor

Desenvolvido com ❤️ usando **Jetpack Compose** e **Material Design 3**

---

## 🐛 Observações

### Limitações da Etapa 1
- DatePicker e TimePicker são **diálogos simulados** (valores fixos)
- Dados são armazenados apenas em **memória** (perdidos ao fechar o app)
- Não há edição ou exclusão de sessões

Essas limitações serão resolvidas na **Etapa 2** com Room, MVVM e Hilt.

---

## 📸 Screenshots

### Tela 1: Home
- Lista de sessões com cards
- FAB para adicionar nova sessão
- Navigation Bar

### Tela 2: Nova Sessão
- Formulário completo
- Validação de campos
- Botão de salvar

### Tela 3: Estatísticas
- Total de horas no mês
- Gráfico de barras por disciplina
- Resumo detalhado

---

## ✅ Checklist de Requisitos da Avaliação

- ✅ Mínimo de 3 telas implementadas
- ✅ Componentes oficiais do Material Design 3
- ✅ Navegação funcional entre telas
- ✅ Consistência visual e boa organização
- ✅ Texto explicativo de até 10 linhas
- ✅ Código bem estruturado e documentado
- ✅ Pronto para apresentação

---

**Boa sorte na avaliação! 🚀📚**
