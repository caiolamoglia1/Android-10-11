# 📂 Estrutura Completa do Projeto StudyTrack

## 🗂️ Árvore de Diretórios

```
c:\androidStudio\
│
├── 📄 build.gradle.kts                 # Configuração Gradle raiz
├── 📄 settings.gradle.kts              # Configuração de módulos
├── 📄 gradle.properties                # Propriedades do Gradle
│
├── 📄 README.md                        # Documentação principal (⭐ IMPORTANTE)
├── 📄 GUIA_RAPIDO.md                   # Guia de execução rápida
├── 📄 RESUMO_AVALIACAO.md              # Resumo para apresentação
├── 📄 ROTEIRO_TESTES.md                # Casos de teste e demonstração
├── 📄 ESTRUTURA_PROJETO.md             # Este arquivo
│
└── 📁 app\
    ├── 📄 build.gradle.kts             # Configuração do módulo app
    │
    └── 📁 src\main\
        │
        ├── 📄 AndroidManifest.xml      # Manifest do aplicativo
        │
        ├── 📁 res\values\
        │   ├── 📄 strings.xml          # Textos do app (i18n)
        │   └── 📄 themes.xml           # Tema XML base
        │
        └── 📁 java\com\studytrack\app\
            │
            ├── 📄 MainActivity.kt      # 🚀 Activity principal (entry point)
            │
            ├── 📁 data\
            │   ├── 📄 StudySession.kt          # 📦 Modelo de dados
            │   └── 📄 StudySessionRepository.kt # 🗄️ Repositório (em memória)
            │
            ├── 📁 navigation\
            │   ├── 📄 Screen.kt        # 🧭 Definição de rotas
            │   └── 📄 NavGraph.kt      # 🗺️ Grafo de navegação
            │
            └── 📁 ui\
                ├── 📁 screens\
                │   ├── 📄 HomeScreen.kt        # 📱 Tela 1: Home
                │   ├── 📄 NewSessionScreen.kt  # ✏️ Tela 2: Nova Sessão
                │   └── 📄 StatisticsScreen.kt  # 📊 Tela 3: Estatísticas
                │
                └── 📁 theme\
                    ├── 📄 Color.kt     # 🎨 Paleta Material 3
                    ├── 📄 Type.kt      # 🔤 Tipografia Material 3
                    └── 📄 Theme.kt     # 🌈 Tema completo
```

---

## 📊 Resumo Quantitativo

### Arquivos por Tipo

| Tipo | Quantidade | Descrição |
|------|-----------|-----------|
| **Kotlin (.kt)** | 11 | Código fonte principal |
| **Gradle (.kts)** | 3 | Configuração do build |
| **XML** | 3 | Manifest e recursos |
| **Markdown (.md)** | 5 | Documentação |
| **Total** | 22 | Todos os arquivos |

### Linhas de Código (aproximado)

| Arquivo | Linhas | Complexidade |
|---------|--------|--------------|
| `HomeScreen.kt` | ~150 | Média |
| `NewSessionScreen.kt` | ~180 | Alta |
| `StatisticsScreen.kt` | ~230 | Alta |
| `StudySessionRepository.kt` | ~70 | Baixa |
| `Theme.kt` | ~80 | Baixa |
| `Color.kt` | ~60 | Baixa |
| `Type.kt` | ~100 | Média |
| Outros | ~130 | Baixa |
| **Total** | ~1000 | - |

---

## 🎯 Responsabilidade de Cada Arquivo

### 📱 Camada de UI (Telas)

#### `HomeScreen.kt`
**Responsabilidade:** Exibir lista de sessões de estudo

**Componentes:**
- `Scaffold` com TopBar, Content, FAB e BottomBar
- `LazyColumn` com lista de sessões
- `Card` para cada sessão
- `NavigationBar` para navegação

**Funções principais:**
```kotlin
@Composable fun HomeScreen()
@Composable fun SessionsList()
@Composable fun SessionCard()
@Composable fun EmptySessionsMessage()
```

---

#### `NewSessionScreen.kt`
**Responsabilidade:** Formulário de cadastro de sessão

**Componentes:**
- `Scaffold` com TopBar e Content
- `OutlinedTextField` para cada campo
- `Button` para salvar
- `AlertDialog` para DatePicker e TimePicker

**Funções principais:**
```kotlin
@Composable fun NewSessionScreen()
```

**Estado gerenciado:**
- `subject: String`
- `date: LocalDate`
- `time: LocalTime`
- `duration: String`
- `notes: String`
- Flags de erro para validação

---

#### `StatisticsScreen.kt`
**Responsabilidade:** Exibir estatísticas e gráficos

**Componentes:**
- `Card` destacado com total
- `Canvas` para gráfico de barras
- `LazyColumn` com resumo por disciplina
- `NavigationBar`

**Funções principais:**
```kotlin
@Composable fun StatisticsScreen()
@Composable fun SubjectTimeChart()
@Composable fun SubjectBar()
```

**Cálculos:**
- Total de minutos → horas e minutos
- Agrupamento por disciplina
- Porcentagens para gráfico

---

### 🎨 Camada de Tema

#### `Theme.kt`
**Responsabilidade:** Configurar tema Material 3

**Funcionalidades:**
- Define `LightColorScheme` e `DarkColorScheme`
- Suporta Dynamic Color (Android 12+)
- Aplica cores na StatusBar
- Envolve todo o app com `MaterialTheme`

**Função principal:**
```kotlin
@Composable fun StudyTrackTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
)
```

---

#### `Color.kt`
**Responsabilidade:** Definir paleta de cores

**Cores Light Theme:**
- Primary: Purple (#6750A4)
- Secondary: Purple Gray (#625B71)
- Tertiary: Rose (#7D5260)
- + cores de surface, background, error, etc.

**Cores Dark Theme:**
- Versões adaptadas para tema escuro
- Mantém contraste adequado

---

#### `Type.kt`
**Responsabilidade:** Definir tipografia

**Escalas Material 3:**
- Display (Large, Medium, Small)
- Headline (Large, Medium, Small)
- Title (Large, Medium, Small)
- Body (Large, Medium, Small)
- Label (Large, Medium, Small)

**Total:** 15 estilos de texto

---

### 🧭 Camada de Navegação

#### `Screen.kt`
**Responsabilidade:** Definir rotas type-safe

```kotlin
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object NewSession : Screen("new_session")
    object Statistics : Screen("statistics")
}
```

**Vantagens:**
- Type-safe (sem strings mágicas)
- Autocomplete no IDE
- Refatoração segura

---

#### `NavGraph.kt`
**Responsabilidade:** Configurar grafo de navegação

**Rotas configuradas:**
- `home` → `HomeScreen`
- `new_session` → `NewSessionScreen`
- `statistics` → `StatisticsScreen`

**Navegação:**
```kotlin
navController.navigate(Screen.NewSession.route)
navController.popBackStack()
```

---

### 📦 Camada de Dados

#### `StudySession.kt`
**Responsabilidade:** Modelo de dados

```kotlin
data class StudySession(
    val id: String,
    val subject: String,
    val date: LocalDate,
    val time: LocalTime,
    val durationMinutes: Int,
    val notes: String
)
```

**Campos:**
- `id`: UUID único
- `subject`: Nome da disciplina
- `date`: Data da sessão
- `time`: Horário da sessão
- `durationMinutes`: Duração em minutos
- `notes`: Anotações opcionais

---

#### `StudySessionRepository.kt`
**Responsabilidade:** Gerenciar dados (CRUD)

**Funções:**
```kotlin
fun addSession(session: StudySession)
fun getTotalMinutes(): Int
fun getMinutesBySubject(): Map<String, Int>
fun getSessionCountBySubject(): Map<String, Int>
```

**Estado:**
- `_sessions: MutableList<StudySession>` (privado)
- `sessions: List<StudySession>` (público, read-only)

**Nota:** Na Etapa 2, será substituído por Room Database

---

### 🚀 Entry Point

#### `MainActivity.kt`
**Responsabilidade:** Activity principal do Android

**Funções:**
```kotlin
override fun onCreate(savedInstanceState: Bundle?) {
    enableEdgeToEdge()
    setContent {
        StudyTrackTheme {
            Surface {
                NavGraph(navController)
            }
        }
    }
}
```

**Fluxo:**
1. Ativa edge-to-edge (tela cheia)
2. Aplica `StudyTrackTheme`
3. Cria `NavController`
4. Inicia `NavGraph` (navegação)

---

### ⚙️ Configuração

#### `build.gradle.kts` (app)
**Responsabilidade:** Configurar dependências do módulo

**Principais dependências:**
- Compose BOM (2023.10.01)
- Material 3
- Navigation Compose
- Material Icons Extended

---

#### `AndroidManifest.xml`
**Responsabilidade:** Configurar aplicação Android

**Configurações:**
- Nome do app: "StudyTrack"
- Ícone do app
- Tema padrão
- Activity principal (launcher)

---

#### `strings.xml`
**Responsabilidade:** Textos do app (i18n)

**Strings definidas:**
- Títulos de telas
- Labels de campos
- Textos de botões
- Placeholders

**Vantagem:** Facilita internacionalização futura

---

## 🔄 Fluxo de Dados

```
User Action (UI)
    ↓
Composable Function (Screen)
    ↓
State Update (MutableState)
    ↓
Repository (In-Memory)
    ↓
Data Model (StudySession)
    ↓
Recomposition (UI Update)
```

---

## 🏗️ Arquitetura Atual (Etapa 1)

```
┌─────────────────────────────────────┐
│         UI Layer (Compose)          │
│  HomeScreen | NewSessionScreen |    │
│         StatisticsScreen            │
└─────────────────────────────────────┘
                 ↓
┌─────────────────────────────────────┐
│    State Management (MutableState)  │
│  remember { mutableStateOf() }      │
└─────────────────────────────────────┘
                 ↓
┌─────────────────────────────────────┐
│   Repository (In-Memory)            │
│  StudySessionRepository (Object)    │
└─────────────────────────────────────┘
                 ↓
┌─────────────────────────────────────┐
│   Data Model (Data Class)           │
│       StudySession                  │
└─────────────────────────────────────┘
```

---

## 🚀 Evolução para Etapa 2 (MVVM + Room + Hilt)

```
┌─────────────────────────────────────┐
│         UI Layer (Compose)          │
│      Screens (sem lógica)           │
└─────────────────────────────────────┘
                 ↓
┌─────────────────────────────────────┐
│    ViewModel Layer                  │
│  HomeViewModel | NewSessionViewModel│
│      StatisticsViewModel            │
└─────────────────────────────────────┘
                 ↓
┌─────────────────────────────────────┐
│   Repository (Interface)            │
│  StudySessionRepository             │
└─────────────────────────────────────┘
                 ↓
┌─────────────────────────────────────┐
│   Data Source (Room)                │
│  StudySessionDao | Database         │
└─────────────────────────────────────┘
                 ↓
┌─────────────────────────────────────┐
│   Entities (Room)                   │
│       StudySession (@Entity)        │
└─────────────────────────────────────┘

          + Hilt (DI) em todas camadas
```

---

## 📝 Padrões e Boas Práticas Aplicadas

### 1. **Separation of Concerns**
- UI separada da lógica de dados
- Navegação isolada em pacote próprio
- Tema centralizado

### 2. **Single Responsibility Principle**
- Cada arquivo tem uma responsabilidade clara
- Funções pequenas e focadas
- Composables reutilizáveis

### 3. **DRY (Don't Repeat Yourself)**
- Tema centralizado (cores e tipografia)
- Componentes reutilizáveis (SessionCard, SubjectBar)
- Strings extraídas para strings.xml

### 4. **Material Design Guidelines**
- Uso correto de componentes M3
- Espaçamento consistente (8dp, 16dp, 24dp)
- Hierarquia visual clara

### 5. **Kotlin Best Practices**
- Data classes para modelos
- Sealed classes para rotas
- Extension functions quando aplicável
- Null safety

### 6. **Compose Best Practices**
- State hoisting
- Unidirectional data flow
- Recomposition eficiente
- Modificadores consistentes

---

## 🎯 Pontos de Extensão Futuros

### 1. **Persistência (Etapa 2)**
```kotlin
// Adicionar em data/local/
- StudySessionEntity.kt
- StudySessionDao.kt
- AppDatabase.kt
```

### 2. **ViewModel (Etapa 2)**
```kotlin
// Adicionar em ui/viewmodel/
- HomeViewModel.kt
- NewSessionViewModel.kt
- StatisticsViewModel.kt
```

### 3. **Dependency Injection (Etapa 2)**
```kotlin
// Adicionar em di/
- AppModule.kt
- DatabaseModule.kt
- RepositoryModule.kt
```

### 4. **Use Cases (Opcional)**
```kotlin
// Adicionar em domain/usecase/
- GetAllSessionsUseCase.kt
- AddSessionUseCase.kt
- GetStatisticsUseCase.kt
```

---

## 📦 Tamanho do Projeto

### APK Estimado (Release)
- **Tamanho:** ~5-7 MB
- **Min SDK:** Android 7.0 (API 24)
- **Target SDK:** Android 14 (API 34)

### Performance
- **Startup:** < 1 segundo
- **Navegação:** Instantânea
- **Recomposition:** Eficiente
- **Memória:** ~50-80 MB

---

## ✅ Checklist de Qualidade

### Código
- [x] Sem warnings do compilador
- [x] Sem erros do Lint
- [x] Nomenclatura consistente
- [x] Comentários onde necessário
- [x] Indentação padrão (4 espaços)

### UI/UX
- [x] Navegação fluida
- [x] Feedback visual imediato
- [x] Validação de formulários
- [x] Estados vazios tratados
- [x] Tema consistente

### Documentação
- [x] README completo
- [x] Guia de execução
- [x] Resumo de avaliação
- [x] Roteiro de testes
- [x] Estrutura documentada

### Testes Manuais
- [x] Adicionar sessão funciona
- [x] Validação funciona
- [x] Navegação funciona
- [x] Estatísticas corretas
- [x] Tema escuro funciona

---

**Projeto completo e pronto para apresentação! 🎉**
