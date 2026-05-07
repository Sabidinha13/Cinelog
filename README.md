# 🎬 CineLog — Catálogo de Filmes (Android Kotlin)

Projeto desenvolvido como trabalho acadêmico. App estilo Letterboxd para catalogar filmes, dar notas, favoritar e gerenciar uma watchlist.

---

## 📁 Estrutura do Projeto

```
CineLog/
├── app/
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/cinelog/app/
│       │   ├── data/
│       │   │   ├── model/
│       │   │   │   └── Movie.kt              ← DATA CLASS (conceito 2)
│       │   │   └── local/
│       │   │       ├── MovieEntity.kt         ← ENTIDADE Room (conceito 3)
│       │   │       ├── MovieDao.kt            ← DAO (queries SQL)
│       │   │       ├── AppDatabase.kt         ← Banco Room + dados iniciais
│       │   │       └── MovieRepository.kt     ← Repositório de dados
│       │   └── ui/
│       │       ├── MainActivity.kt            ← CICLO DE VIDA + BOTTOM NAV (conceitos 1 e 6)
│       │       ├── MovieDetailActivity.kt     ← Tela de detalhe
│       │       ├── AddMovieActivity.kt        ← Tela de adicionar filme
│       │       ├── adapter/
│       │       │   ├── MovieAdapter.kt        ← RECYCLERVIEW ADAPTER Grid (conceito 4)
│       │       │   └── MovieListAdapter.kt    ← RECYCLERVIEW ADAPTER Linear
│       │       ├── fragments/
│       │       │   ├── HomeFragment.kt        ← FRAGMENT 1 + ciclo de vida (conceitos 5 e 6)
│       │       │   ├── WatchlistFragment.kt   ← FRAGMENT 2
│       │       │   └── ProfileFragment.kt     ← FRAGMENT 3
│       │       └── viewmodel/
│       │           └── MovieViewModel.kt      ← ViewModel (LiveData, coroutines)
│       └── res/
│           ├── layout/           ← XMLs de layout
│           ├── navigation/       ← nav_graph.xml
│           ├── menu/             ← bottom_nav_menu.xml
│           ├── drawable/         ← ícones SVG
│           ├── color/            ← seletores de cor
│           └── values/           ← colors, strings, themes
```

---

## 📌 Conceitos Implementados

### 1. Bottom Navigation
- Arquivo: `res/menu/bottom_nav_menu.xml` e `activity_main.xml`
- Classe: `MainActivity.kt` → `setupNavigation()`
- Integrado com **Navigation Component** (`NavController`)
- 3 abas: Catálogo, Watchlist e Perfil

### 2. Data Class (Classe de Dados)
- Arquivo: `data/model/Movie.kt`
- Kotlin gera automaticamente `equals()`, `hashCode()`, `toString()`, `copy()`
- Representa o filme na camada de domínio (independente do banco)

### 3. Entidade
- Arquivo: `data/local/MovieEntity.kt`
- Anotada com `@Entity(tableName = "movies")`
- `@PrimaryKey(autoGenerate = true)` para IDs automáticos
- `@ColumnInfo` para nomear colunas
- Métodos `toMovie()` e `fromMovie()` para converter entre entidade e data class

### 4. RecyclerView
- Adapters: `MovieAdapter.kt` (grid 2 colunas) e `MovieListAdapter.kt` (lista linear)
- `ListAdapter` + `DiffUtil.ItemCallback` para atualizações eficientes
- `GridLayoutManager` no HomeFragment
- `LinearLayoutManager` no WatchlistFragment
- ViewHolder pattern para melhor performance

### 5. Fragments
- `HomeFragment.kt` — Catálogo com grid, busca e filtros por chips
- `WatchlistFragment.kt` — Filmes não assistidos em lista linear
- `ProfileFragment.kt` — Estatísticas e insights do usuário
- Todos compartilham o mesmo `MovieViewModel` via `activityViewModels()`

### 6. Ciclo de Vida
- **MainActivity** implementa todos os métodos: `onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, `onRestart`, `onDestroy`
- **HomeFragment** implementa: `onAttach`, `onCreate`, `onCreateView`, `onViewCreated`, `onStart`, `onResume`, `onPause`, `onStop`, `onDestroyView`, `onDetach`
- Todos os métodos emitem `Log.d(TAG, "metodo()")` — verificar no **Logcat** com filtro `Lifecycle`

---

## 🛠️ Como rodar o projeto

1. Abra o Android Studio (Hedgehog ou superior)
2. `File → Open` → selecione a pasta `CineLog`
3. Aguarde o Gradle sync
4. Execute no emulador (API 26+) ou dispositivo físico

---

## 🎥 Roteiro para o vídeo (máx 3 min)

1. **(0:00–0:20)** Apresentar o app: "CineLog, um catálogo de filmes estilo Letterboxd"
2. **(0:20–0:40)** Mostrar a **Bottom Navigation** — navegar entre as 3 abas
3. **(0:40–1:00)** Mostrar os **Fragments**: Catálogo (HomeFragment), Watchlist, Perfil
4. **(1:00–1:20)** Mostrar a **RecyclerView** — grid de filmes, rolar a lista
5. **(1:20–1:40)** Mostrar o código: **data class Movie** e **@Entity MovieEntity**
6. **(1:40–2:10)** Mostrar o **Logcat** com os logs do ciclo de vida (filtrar por "Lifecycle")
7. **(2:10–2:40)** Demonstrar o app: adicionar filme, dar nota, favoritar
8. **(2:40–3:00)** Encerramento

---

## 📦 Dependências principais

| Biblioteca | Uso |
|---|---|
| Navigation Component | Bottom Navigation + Fragments |
| Room | Banco de dados (Entity, DAO) |
| ViewModel + LiveData | Arquitetura, ciclo de vida |
| RecyclerView | Listas de filmes |
| Glide | Carregamento de posters |
| Material 3 | Componentes visuais |
| Coroutines | Operações assíncronas |
