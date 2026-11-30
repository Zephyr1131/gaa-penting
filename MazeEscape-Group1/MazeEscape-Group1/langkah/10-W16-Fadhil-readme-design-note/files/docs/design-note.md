# Design Note — Maze Escape (Group #1)

ES234317 Algorithm and Data Structures · Semester Ganjil 2025/2026
Dimas Dwi Darmawan (5026251058) · Mohammad Daffa Balthazar Rusbini (5026251106) · Fadhil Mauludi (5026251221)

Repository: `<isi URL GitHub>` · Commit: `<isi hash commit final>`

---

## Halaman 1 — UML final dan trace BFS

```mermaid
classDiagram
    class MazeApp {
        -game : GameState
        -hint : Cell
        +MazeApp(game)
        ~step(dr, dc) void
        ~showHint() void
        ~restart() void
    }
    class GameState {
        -player : Cell
        -moves : int
        +move(dr, dc) boolean
        +reset() void
        +route() List~Cell~
        +won() boolean
    }
    class Maze {
        -rows : List~String~
        +open(p) boolean
        +neighbours(p) List~Cell~
        +start() Cell
        +exit() Cell
    }
    class PathFinder {
        <<interface>>
        +path(maze, from, to) List~Cell~
    }
    class BfsFinder {
        +path(maze, from, to) List~Cell~
    }
    class Cell {
        <<record>>
        +row() int
        +col() int
        +offset(dr, dc) Cell
    }
    class Direction {
        <<enum>>
        UP, DOWN, LEFT, RIGHT
        +between(from, to)$ Direction
    }
    MazeApp --> "1" GameState
    GameState --> "1" Maze
    GameState --> "1" PathFinder
    PathFinder <|.. BfsFinder
    Maze --> Cell : start, exit
    BfsFinder ..> Maze : traverses
    MazeApp ..> Direction : hint label
```

Perubahan dari UML starter: `Direction` (enum baru untuk fitur), method package-private
`step`, `showHint`, `restart` di `MazeApp` agar bisa diuji tanpa jendela.

**Trace BFS pada `S#E / ...`** (urutan tetangga atas, bawah, kiri, kanan):

| Diambil | Queue setelah ekspansi | Parent dicatat |
|---|---|---|
| (0,0) | [(1,0)] | (1,0) ← (0,0) |
| (1,0) | [(1,1)] | (1,1) ← (1,0) |
| (1,1) | [(1,2)] | (1,2) ← (1,1) |
| (1,2) | [(0,2)] | (0,2) ← (1,2) |
| (0,2) | exit diambil → berhenti | |

Rute: (0,0) → (1,0) → (1,1) → (1,2) → (0,2), 4 langkah. Hint dari start: (1,0). Detail: `docs/bfs-trace.md`.

---

## Halaman 2 — Keputusan, pengujian, kontribusi

**Tie-break (`S. / .E`).** Urutan atas-bawah-kiri-kanan → hint pertama **Down**, panjang 2.
Urutan kanan-bawah-kiri-atas → hint pertama **Right**, panjang 2. Panjang selalu minimum karena
edge berbobot sama dan queue FIFO memproses per lapisan; hint bisa berbeda karena ada dua rute
terpendek. Urutan tetap membuat hint deterministik. Detail: `docs/tie-break-complexity.md`.

**Kompleksitas.** Waktu O(V + E): tiap kotak masuk queue ≤ 1 kali (ditandai saat ditemukan), tiap
edge diperiksa dua kali. Ruang O(V): `HashMap` parent dan `ArrayDeque` hanya berisi kotak terbuka
yang ditemukan; tidak ada array untuk kotak dinding.

**Hasil pengujian** (`java -cp out maze.Checks milestones`): semua grup lulus —
A neighbours, B move, C BFS (detour 4 langkah, `S. / .E` dengan siklus, `S#E` kosong,
endpoint sama, DEMO 11 langkah), route dari posisi saat ini, siklus hidup hint di UI, dan fitur arah.
Uji manual: `java -cp out maze.MazeApp unreachable` menampilkan "The exit cannot be reached from here."

**Playtest.** `<ringkas dari docs/playtest.md: tugas, aksi pertama, hasil, revisi/alasan>`

**Kontribusi.**

| Anggota | Kontribusi utama |
|---|---|
| Fadhil Mauludi | Setup repo & header, Checks milestone A/B dan C, README, design note |
| Dimas Dwi Darmawan | TODO A neighbours + trace graph, integrasi Hint/keyboard/fixture di UI, fitur hint berlabel arah + playtest |
| M. Daffa Balthazar R. | TODO B move, TODO C BFS + trace, Checks UI/fitur, analisis tie-break & kompleksitas |
