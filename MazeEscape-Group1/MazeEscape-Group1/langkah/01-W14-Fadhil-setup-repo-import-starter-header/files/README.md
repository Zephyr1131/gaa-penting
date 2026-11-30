# Maze Escape · ES234317 — Group #1

Group Capstone Project, ES234317 Algorithm and Data Structures, Semester Ganjil 2025/2026.

| No | NRP | Nama |
|---|---|---|
| 1 | 5026251058 | Dimas Dwi Darmawan |
| 2 | 5026251106 | Mohammad Daffa Balthazar Rusbini |
| 3 | 5026251221 | Fadhil Mauludi |

Starter: https://github.com/cakshon/ES234317-DSA-26-FinalProject
Spesifikasi lengkap: `docs/Maze_Escape_Guide.pdf`.

## Build and run
Dari folder ini, dengan JDK 17+:

    javac --release 17 -d out "@sources.txt"
    java -cp out maze.Checks
    java -cp out maze.Checks milestones
    java -cp out maze.MazeApp

Di IDE, tandai `src` dan `test` sebagai source root lalu jalankan `maze.MazeApp`.
File Java baru ditambahkan ke `sources.txt`.

## Tugas
A. `Maze.neighbours` — edge legal.
B. `GameState.move` — langkah legal dan hitungan langkah.
C. `BfsFinder.path` — BFS dan rekonstruksi rute terpendek.
D. Satu fitur kecil + playtest.
