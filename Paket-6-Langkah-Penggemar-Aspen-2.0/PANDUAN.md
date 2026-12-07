# Paket 6 Langkah Terakhir: Garden Maze Escape (Penggemar Aspen)

Paket ini melengkapi repo sesuai `docs/Maze_Escape_Guide.pdf`. Setiap anggota meng-commit langkah miliknya sendiri
dari akun GitHub masing-masing. **Animasi tidak diubah sama sekali.** Yang berubah hanya hint, tombol/keyboard,
Checks, dan dokumen.

Paket ini dibuat dari commit `b6898fa` ("Memberi nama kelompok dan anggota kelompok ..."). Kalau ada orang yang
mengubah `MazeApp.java` atau `Checks.java` sebelum langkah di bawah selesai, jangan timpa begitu saja: perubahan
mereka akan hilang. Minta paketnya disesuaikan dulu.

## Pembagian

| No | Siapa | Isi | File |
|---|---|---|---|
| 01 | Fadhil | `.gitignore`, hapus `bin/` dan `out/` dari repo | `.gitignore` |
| 02 | Dimas | Hint menandai **kotak berikutnya** (index 1) dengan sorotan dan panah; penanda hilang setelah langkah berhasil dan restart; pesan "exit tidak terjangkau" dan "sudah di finish"; fixture `java -cp out maze.MazeApp unreachable` | `HintTracker.java` (baru), `MazeApp.java`, `sources.txt` |
| 03 | Dimas | Tombol dan keyboard memakai `Action` yang sama: **H** hint, **R** ulangi, **N** ganti taman | `MazeApp.java` |
| 04 | Daffa | Checks milestone C (BFS) dan rute dari posisi saat ini, sesuai tabel Guide langkah 12 | `test/maze/Checks.java` |
| 05 | Daffa | Checks siklus hint dan fitur peta acak | `test/maze/Checks.java` |
| 06 | Fadhil | README final dan draf design note 2 halaman | `README.md`, `docs/design-note.md` |

**Urutan wajib 01 → 06.** Langkah 01 harus pertama supaya folder `out/` hasil compile tidak ikut ter-commit.
Langkah 05 butuh `HintTracker` dari langkah 02.

Hasil `java -cp out maze.Checks milestones` yang diharapkan:

| Setelah langkah | Hasil |
|---|---|
| 01, 02, 03 | `All 143 checks passed.` |
| 04 | `All 167 checks passed.` |
| 05, 06 | `All 187 checks passed.` |

## Persiapan (sekali, di laptop masing-masing)

```powershell
git config --global user.name  "Nama Kamu"
git config --global user.email "email-yang-terdaftar-di-akun-github@contoh.com"
```

Email harus sama dengan email di akun GitHub (Settings → Emails) supaya commit terhitung di profil.
Taruh folder paket ini **di samping** folder repo, bukan di dalamnya:

```
Documents/
├── Paket-6-Langkah-Penggemar-Aspen/   ← paket ini (jangan di-commit)
└── ES234317-DSA-26-FinalProject_Penggemar-Aspen/   ← repo
```

## Cara mengerjakan satu langkah

Dari dalam folder repo (contoh langkah 02):

```powershell
git pull
powershell -ExecutionPolicy Bypass -File ..\Paket-6-Langkah-Penggemar-Aspen\terapkan.ps1 02
```

Di Mac/Linux: `bash ../Paket-6-Langkah-Penggemar-Aspen/terapkan.sh 02`

Script menyalin file langkah itu ke repo, meng-compile, dan menjalankan Checks. Lalu:

```powershell
java -cp out maze.MazeApp        # coba mainkan
git status                       # pastikan hanya file langkah itu yang berubah
git add -A
git commit -F ..\Paket-6-Langkah-Penggemar-Aspen\langkah\02-Dimas-hint-kotak-berikutnya\COMMIT_MESSAGE.txt
git log -1                       # pastikan author = nama kamu sendiri, tanpa baris Co-authored-by
git push
```

Tanpa script: salin isi folder `files` dari langkah itu ke folder repo (timpa file lama). Khusus langkah 01,
jalankan juga `git rm -r --cached bin out`.

Kalau repo yang dipakai adalah fork (punya Fadhil), setelah push buat pull request ke repo Dimas,
atau push langsung ke repo Dimas kalau sudah jadi collaborator.

## Cek manual setelah langkah 02 dan 03

1. Tekan **H** atau tombol **Hint (H)**: satu kotak di sebelah pemain disorot kuning dengan panah, dan status bar
   menyebut arah serta sisa langkah. Jumlah langkah tidak bertambah.
2. Melangkah satu kotak: sorotan hilang. Tekan H lagi: sorotan muncul di kotak berikutnya dari posisi baru.
3. Tekan **R**: kembali ke awal, langkah 0, tidak ada sorotan.
4. `java -cp out maze.MazeApp unreachable`, lalu tekan H: status bar menulis "exit tidak bisa dijangkau".

## Yang harus diisi sendiri setelah langkah 06

Di `docs/design-note.md`, semua bagian bertanda `[ISI ...]`:

1. **URL repo dan hash commit final.**
2. **Fitur utama dan playtest asli** (Guide langkah 13): minta satu teman sekelas mencoba tanpa dibantu, catat tugas,
   tindakan pertama, apa yang terjadi, dan revisi atau alasan desain dipertahankan. Jangan dikarang.
3. **Kontribusi anggota** dan **penggunaan alat bantu** sesuai kebijakan mata kuliah. Tulis apa adanya.

Commit perubahan itu sebagai commit tambahan. Design note boleh diekspor ke PDF kalau diminta 2 halaman PDF.

## Persiapan demo (5 menit)

Setiap anggota menjelaskan satu keputusan kode dan satu tes yang menangkap kesalahannya. Pelajari file langkah
sendiri sampai bisa menjelaskan tanpa membaca:

| Anggota | Keputusan kode | Tes yang menangkap kesalahan |
|---|---|---|
| Dimas | Hint hanya menandai `route().get(1)` dan dihapus setelah langkah berhasil (`HintTracker.afterMove`); tombol dan keyboard berbagi satu `Action` | Grup D: "legal step clears the marker", "rejected move keeps the marker" |
| Daffa | BFS menandai sel saat **ditemukan** dan mencatat parent sekali, lalu rekonstruksi dari exit | Grup C: `S./.E` tetap berhenti walaupun ada loop; tie-break mengikuti urutan arah. Mengganti antrean menjadi LIFO membuat grup C gagal |
| Fadhil | Fixture dan cakupan tes: `S#E/...`, `S./.E`, `S#E`, titik awal = tujuan; repo bisa di-build ulang dari nol | Checks milestone; clone baru + perintah README menghasilkan `All 187 checks passed.` |

Langkah terakhir: minta satu anggota meng-clone repo ke folder baru, jalankan tiga perintah di README, dan pastikan
hasilnya sama ("Ask a teammate to verify a fresh checkout").
