# Maze Escape · ES234317 — Group #1

Group Capstone Project, ES234317 Algorithm and Data Structures, Semester Ganjil 2025/2026.
Game desktop Java Swing: bawa pemain **P** dari entrance **S** ke exit **E**. Tombol **Hint**
menunjukkan satu langkah pada rute terpendek (BFS) dari posisi saat ini.

| No | NRP | Nama |
|---|---|---|
| 1 | 5026251058 | Dimas Dwi Darmawan |
| 2 | 5026251106 | Mohammad Daffa Balthazar Rusbini |
| 3 | 5026251221 | Fadhil Mauludi |

Starter: https://github.com/cakshon/ES234317-DSA-26-FinalProject
Spesifikasi lengkap: `docs/Maze_Escape_Guide.pdf`.

## Build, run, test
Dari folder ini, dengan JDK 17+:

    javac --release 17 -d out "@sources.txt"
    java -cp out maze.Checks milestones
    java -cp out maze.MazeApp
    java -cp out maze.MazeApp unreachable

Perintah terakhir membuka peta `S#E` untuk uji manual "exit tidak terjangkau".
Di IDE, tandai `src` dan `test` sebagai source root lalu jalankan `maze.MazeApp`.

## Kontrol

| Aksi | Tombol | Keyboard |
|---|---|---|
| Gerak | Up / Down / Left / Right | Panah |
| Hint | Hint (H) | H |
| Restart | Restart (R) | R |

## Struktur

| File | Isi |
|---|---|
| `src/maze/Cell.java` | Koordinat (record) |
| `src/maze/Maze.java` | Peta + `neighbours` (TODO A) |
| `src/maze/GameState.java` | Posisi, langkah, `move` (TODO B), `route` |
| `src/maze/PathFinder.java` | Interface pencari rute |
| `src/maze/BfsFinder.java` | BFS + rekonstruksi parent (TODO C) |
| `src/maze/Direction.java` | Label + panah arah (fitur) |
| `src/maze/MazeApp.java` | Papan Swing, input, hint |
| `test/maze/Checks.java` | Pengecekan otomatis tanpa membuka jendela |

## Fitur tambahan
**Hint berlabel arah:** kotak hint diberi warna kuning dengan panah besar, dan pesan menyebut
arah serta sisa langkah, misalnya `Hint: go Down ↓ to (1,0)  (4 moves to the exit).`
Latar belakang dan playtest: `docs/playtest.md`.

## Dokumen
- `docs/week1-graph.md` — peta sebagai graph, keputusan TODO A dan B
- `docs/bfs-trace.md` — kontrak `path` dan trace BFS
- `docs/tie-break-complexity.md` — tie-break, kebenaran, O(V + E)
- `docs/playtest.md` — kebutuhan pemain, alternatif, catatan playtest
- `docs/design-note.md` — design note dua halaman untuk submission

## Kontribusi

| Anggota | Week 14 | Week 15 (Checking Point 1) | Week 16 (Checking Point 2 + Final) |
|---|---|---|---|
| Fadhil Mauludi | Setup repo, import starter + header, Checks milestone A/B | Checks milestone C + route | README, design note |
| Dimas Dwi Darmawan | TODO A `Maze.neighbours`, trace graph | Integrasi Hint di UI, key binding, fixture | Fitur hint berlabel arah, playtest |
| M. Daffa Balthazar R. | TODO B `GameState.move` | TODO C `BfsFinder` + trace BFS | Checks UI/fitur, tie-break & kompleksitas |
