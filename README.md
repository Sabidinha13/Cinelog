# 🎬 CineLog — Catálogo de Filmes (Android Kotlin)

Projeto desenvolvido como trabalho acadêmico. App estilo Letterboxd para catalogar filmes, dar notas, favoritar e gerenciar uma watchlist.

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
