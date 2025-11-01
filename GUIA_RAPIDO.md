# 🚀 Guia Rápido de Execução - StudyTrack

## 📋 Checklist de Verificação

Antes de executar, verifique se você tem todos os arquivos:

### Estrutura de Arquivos Criados

```
c:\androidStudio\
├── app\
│   ├── build.gradle.kts                     ✅ Configuração do Gradle
│   └── src\main\
│       ├── AndroidManifest.xml              ✅ Manifest do app
│       ├── java\com\studytrack\app\
│       │   ├── MainActivity.kt              ✅ Activity principal
│       │   ├── data\
│       │   │   ├── StudySession.kt          ✅ Modelo de dados
│       │   │   └── StudySessionRepository.kt ✅ Repositório
│       │   ├── navigation\
│       │   │   ├── Screen.kt                ✅ Rotas
│       │   │   └── NavGraph.kt              ✅ Navegação
│       │   └── ui\
│       │       ├── screens\
│       │       │   ├── HomeScreen.kt        ✅ Tela Home
│       │       │   ├── NewSessionScreen.kt  ✅ Tela Nova Sessão
│       │       │   └── StatisticsScreen.kt  ✅ Tela Estatísticas
│       │       └── theme\
│       │           ├── Color.kt             ✅ Cores Material 3
│       │           ├── Type.kt              ✅ Tipografia
│       │           └── Theme.kt             ✅ Tema
│       └── res\values\
│           ├── strings.xml                  ✅ Textos do app
│           └── themes.xml                   ✅ Tema XML
└── README.md                                ✅ Documentação completa
```

---

## ⚡ Passos Rápidos para Executar

### 1. Abrir no Android Studio

```powershell
# Navegue até a pasta do projeto
cd c:\androidStudio

# Abra o Android Studio (se não estiver aberto)
# File > Open > Selecione a pasta c:\androidStudio
```

### 2. Sincronizar Gradle

No Android Studio:
1. Aguarde a notificação "Gradle files have changed"
2. Clique em **"Sync Now"**
3. Aguarde a sincronização completar (pode levar alguns minutos na primeira vez)

### 3. Verificar Configurações

Verifique se está tudo OK:
- **SDK:** Android SDK 34 instalado
- **Build Tools:** Versão compatível
- **JDK:** JDK 8 ou superior configurado

### 4. Executar o App

**Opção A - Emulador:**
```
1. Tools > Device Manager
2. Create Device (se não tiver)
3. Escolha Pixel 5 ou similar
4. Sistema: Android 12 (API 31) ou superior
5. Clique em "Run" (▶️)
```

**Opção B - Dispositivo Físico:**
```
1. Ative "Opções do desenvolvedor" no seu Android
2. Ative "Depuração USB"
3. Conecte via USB
4. Clique em "Run" (▶️)
```

---

## 🎯 Testando as Funcionalidades

### Fluxo de Teste Completo

1. **Tela Home (inicial)**
   - ✅ Veja as 5 sessões de exemplo
   - ✅ Navegue pelos cards
   - ✅ Observe os emojis e formatação

2. **Adicionar Nova Sessão**
   - ✅ Clique no botão FAB (+)
   - ✅ Preencha todos os campos obrigatórios
   - ✅ Teste a validação (deixe campos vazios)
   - ✅ Salve uma sessão válida
   - ✅ Observe a tela Home atualizada

3. **Ver Estatísticas**
   - ✅ Clique na tab "Estatísticas" (ícone de gráfico)
   - ✅ Veja o total de horas do mês
   - ✅ Observe o gráfico de barras
   - ✅ Veja o detalhamento por disciplina

4. **Navegação**
   - ✅ Use a NavigationBar para alternar entre telas
   - ✅ Use o botão "Voltar" na tela de nova sessão
   - ✅ Teste a navegação completa

---

## 🐛 Troubleshooting (Resolução de Problemas)

### Problema: "Sync failed"

**Solução:**
```powershell
# Limpe o cache do Gradle
./gradlew clean

# Ou no Android Studio:
# File > Invalidate Caches > Invalidate and Restart
```

### Problema: "Cannot resolve symbol 'R'"

**Solução:**
1. Build > Clean Project
2. Build > Rebuild Project
3. Aguarde a sincronização completar

### Problema: "SDK not found"

**Solução:**
1. File > Project Structure
2. SDK Location
3. Configure o caminho do Android SDK
4. Instale Android SDK 34 se necessário

### Problema: Erro de compilação no Kotlin

**Solução:**
Verifique a versão do Kotlin no `build.gradle.kts`:
```kotlin
kotlinOptions {
    jvmTarget = "1.8"
}
```

---

## 📦 Dependências Principais

Já incluídas no `build.gradle.kts`:

```kotlin
// Compose BOM (gerencia versões automaticamente)
implementation(platform("androidx.compose:compose-bom:2023.10.01"))

// Material Design 3
implementation("androidx.compose.material3:material3")

// Navigation Compose
implementation("androidx.navigation:navigation-compose:2.7.5")

// Icons Extended
implementation("androidx.compose.material:material-icons-extended")
```

---

## 🎨 Personalizações Opcionais

### Mudar Cores do Tema

Edite o arquivo `Color.kt`:

```kotlin
val Primary = Color(0xFF6750A4)  // Roxo padrão
// Mude para:
val Primary = Color(0xFF1976D2)  // Azul Material
```

### Adicionar Mais Ícones

No `HomeScreen.kt` ou outros arquivos, você pode usar:

```kotlin
import androidx.compose.material.icons.filled.*
// Centenas de ícones disponíveis!
```

---

## 📊 Demonstração para Avaliação

### Roteiro de Apresentação

1. **Introdução (1 min)**
   - "Apresento o StudyTrack, app de gerenciamento de hábitos de estudo"
   - Mostre a tela inicial

2. **Funcionalidade 1 - Visualização (30s)**
   - Mostre a lista de sessões
   - Explique os cards com disciplina, data e duração

3. **Funcionalidade 2 - Cadastro (1 min)**
   - Clique no FAB
   - Preencha o formulário
   - Mostre a validação
   - Salve e volte para a Home

4. **Funcionalidade 3 - Estatísticas (1 min)**
   - Navegue para Estatísticas
   - Mostre o total do mês
   - Explique o gráfico de barras
   - Mostre o detalhamento

5. **Material Design 3 (30s)**
   - Destaque os componentes usados
   - Mostre a consistência visual
   - Explique a paleta de cores

6. **Conclusão (30s)**
   - Recapitule as 3 telas
   - Mencione próximos passos (Etapa 2)

**Tempo total: ~4 minutos**

---

## ✅ Checklist Final Antes de Apresentar

- [ ] App compila sem erros
- [ ] App executa no emulador/dispositivo
- [ ] Todas as 3 telas funcionam
- [ ] Navegação está fluida
- [ ] Validação de formulário funciona
- [ ] Dados aparecem corretamente
- [ ] Tema Material 3 está aplicado
- [ ] Não há crashes ou bugs visíveis

---

## 💡 Dicas Extras

### Performance

- O app é leve e rápido (Jetpack Compose)
- Navegação é instantânea
- Sem operações de I/O (dados em memória)

### Acessibilidade

- Teste com TalkBack ativado
- Todos os elementos têm `contentDescription`
- Contraste de cores adequado

### Tema Escuro

- O app suporta automaticamente tema escuro
- Configure nas configurações do Android
- Dynamic Color funciona no Android 12+

---

## 🎓 Documentação de Referência

### Material Design 3
- https://m3.material.io/

### Jetpack Compose
- https://developer.android.com/jetpack/compose

### Navigation Compose
- https://developer.android.com/jetpack/compose/navigation

---

**Você está pronto! 🚀**

Execute o app e boa apresentação na sua avaliação! 📱✨
