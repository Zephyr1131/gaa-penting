# Panduan Repo — Maze Escape (Group #1, ES234317)

Paket ini berisi kode Group Capstone Project yang **sudah dipecah jadi 10 langkah**.
**Belum ada yang di-commit.** Setiap anggota meng-commit langkah miliknya sendiri dari akun
GitHub masing-masing, sesuai jadwal minggu, supaya riwayat commit menunjukkan semua berkontribusi.

| No | NRP | Nama | Akun di panduan |
|---|---|---|---|
| 1 | 5026251058 | Dimas Dwi Darmawan | Dimas |
| 2 | 5026251106 | Mohammad Daffa Balthazar Rusbini | Daffa |
| 3 | 5026251221 | Fadhil Mauludi | Fadhil (pemilik repo) |

---

## 1. Persiapan sekali (Fadhil)

1. Di GitHub: **New repository** → nama misalnya `ES234317-MazeEscape-Group1`.
   - **Jangan** centang "Add a README", ".gitignore", atau license (repo harus kosong).
   - **Jangan fork** repo dosen: fork membawa commit dosen, jadi akun dosen ikut tercatat sebagai contributor.
2. **Settings → Collaborators → Add people** → undang akun GitHub Dimas dan Daffa. Mereka harus menerima undangan via email/notifikasi.

## 2. Persiapan tiap anggota (sekali, di laptop masing-masing)

```powershell
git config --global user.name  "Nama Kamu"
git config --global user.email "email-yang-terdaftar-di-akun-github@contoh.com"
git clone https://github.com/<akun-fadhil>/ES234317-MazeEscape-Group1.git
```

- Email **harus sama** dengan email di akun GitHub (Settings → Emails), kalau tidak commit tidak terhitung di profil kamu.
- Butuh JDK 17+ (`java -version`).
- Taruh folder paket ini (`MazeEscape-Group1`) **di samping** folder repo, bukan di dalamnya:

```
Documents/
├── MazeEscape-Group1/        ← paket ini (jangan di-commit)
└── ES234317-MazeEscape-Group1/   ← repo hasil clone
```

**Supaya tidak ada contributor lain:** commit pakai `git` biasa dari akun sendiri. Jangan commit lewat
asisten/agent AI yang otomatis menambah baris `Co-authored-by:` di pesan commit. Cek dengan `git log`
sebelum `git push` — yang muncul hanya nama kamu.

## 3. Cara mengerjakan satu langkah

Dari dalam folder repo:

```powershell
git pull
powershell -ExecutionPolicy Bypass -File ..\MazeEscape-Group1\terapkan.ps1 02
```

Script menyalin isi `langkah\02-...\files\` ke repo, compile, lalu menjalankan cek. Setelah itu:

```powershell
java -cp out maze.MazeApp          # coba mainkan
git status                         # pastikan hanya file langkah itu yang berubah
git add -A
git commit -F ..\MazeEscape-Group1\langkah\02-W14-Dimas-todo-A-maze-neighbours\COMMIT_MESSAGE.txt
git push
```

Tanpa script: salin manual isi folder `files` ke folder repo (timpa file lama), lalu perintah yang sama.
Folder `out/` sudah diabaikan oleh `.gitignore`.

**Urutan wajib diikuti** (01 → 10), karena langkah berikutnya bergantung pada yang sebelumnya.
Selalu `git pull` sebelum mulai. Sebaiknya tiap langkah di-commit di hari yang berbeda, jangan sekaligus.

## 4. Jadwal dan pembagian

### Week 14 — playable movement & restart (minggu ini)

| No | Siapa | Isi | Yang diubah |
|---|---|---|---|
| 01 | Fadhil | Import starter + header kelompok di semua file Java, `.gitignore`, README | semua file starter |
| 02 | Dimas | **TODO A** `Maze.neighbours` + trace graph Week 1 | `Maze.java`, `docs/week1-graph.md` |
| 03 | Daffa | **TODO B** `GameState.move` | `GameState.java` |
| 04 | Fadhil | Checks milestone A dan B | `test/maze/Checks.java` |

Catatan: di langkah 01–03, `java -cp out maze.Checks milestones` **memang** berhenti dengan error
karena cek bawaan starter sudah menguji bagian yang belum dikerjakan. Mulai langkah 04 semua cek lulus.

### Week 15 — Checking Point 1: hint rute terpendek (BFS)

| No | Siapa | Isi | Yang diubah |
|---|---|---|---|
| 05 | Daffa | **TODO C** `BfsFinder` (queue FIFO, parent, rekonstruksi) + trace BFS | `BfsFinder.java`, `docs/bfs-trace.md` |
| 06 | Dimas | Integrasi Hint di UI: pesan "exit tak terjangkau", tombol/keyboard H dan R, fixture `unreachable` | `MazeApp.java` |
| 07 | Fadhil | Checks milestone C + route dari posisi saat ini | `test/maze/Checks.java` |

Setelah langkah 07: submit link GitHub ke **Checking Point 1**.

### Week 16 — Checking Point 2 + Final Submission: fitur, verifikasi, dokumen

| No | Siapa | Isi | Yang diubah |
|---|---|---|---|
| 08 | Dimas | **Fitur**: hint berlabel arah (kotak kuning + panah, pesan menyebut arah & sisa langkah) | `Direction.java` (baru), `MazeApp.java`, `sources.txt`, `docs/playtest.md` |
| 09 | Daffa | Checks siklus hint di UI + fitur, analisis tie-break & kompleksitas | `test/maze/Checks.java`, `docs/tie-break-complexity.md` |
| 10 | Fadhil | README final + design note 2 halaman | `README.md`, `docs/design-note.md` |

Ringkasan beban: Fadhil 4 commit (setup, tes, dokumen), Dimas 3 commit (TODO A, UI, fitur),
Daffa 3 commit (TODO B, TODO C/BFS, tes UI + analisis). Ketiganya memegang kode inti.

## 5. Yang harus dikerjakan sendiri (tidak bisa disiapkan dari sini)

1. **Playtest asli** (Week 16, setelah langkah 08): minta satu teman sekelas mencoba fitur tanpa dibantu,
   lalu isi tabel di `docs/playtest.md` (Dimas). Ini harus data nyata — jangan dikarang.
2. **Design note** (`docs/design-note.md`, setelah langkah 10): isi URL repo, hash commit final, dan ringkasan playtest.
   Commit sebagai perubahan tambahan.
3. **Demo / video**: setiap anggota menjelaskan satu keputusan kode miliknya dan satu tes yang bisa menangkap kesalahannya
   (Dimas: urutan arah & simetri edge; Daffa: tandai saat ditemukan & rekonstruksi parent; Fadhil: kasus uji fixture).
   Pelajari file langkah masing-masing sampai bisa menjelaskan tanpa membaca.
4. **Final submission**: link GitHub (+ hash commit), video, dan form peer evaluation sesuai instruksi di myITS Classroom.

## 6. Catatan header

Header yang dipakai persis seperti instruksi: `Semester Ganjil, 2025/2026`. Spesifikasi PDF tertulis
`Gasal 2026/2027`. Kalau asdos minta diganti, cukup find-and-replace baris itu di semua file `.java`
lalu commit sebagai perubahan kecil.

## 7. Cek cepat build

```powershell
javac --release 17 -d out "@sources.txt"
java -cp out maze.Checks milestones
java -cp out maze.MazeApp
java -cp out maze.MazeApp unreachable
```

Hasil akhir yang diharapkan (setelah langkah 09): `All 168 checks passed.`
