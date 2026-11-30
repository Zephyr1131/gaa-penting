# Week 3 — Fitur dan Playtest

## Kebutuhan pemain

**Pemain:** pemain pertama kali yang belum pernah memainkan Maze Escape.
**Kesulitan:** setelah menekan Hint, tanda `+` kecil di papan mudah terlewat, sehingga
pemain tidak tahu harus melangkah ke mana.

## Dua alternatif

| | Alternatif 1: label arah yang terlihat | Alternatif 2: pesan nama kotak |
|---|---|---|
| Tampilan | Kotak hint diberi warna kuning + panah besar (↑ ↓ ← →), pesan menyebut arah | Pesan "Next step: (1,0)" |
| Kelebihan | Langsung terlihat di papan, tanpa membaca koordinat | Paling sederhana |
| Kekurangan | Sedikit kode tambahan (`Direction`) | Pemain harus menerjemahkan koordinat ke arah |

**Pilihan:** Alternatif 1, karena pemain tidak perlu memahami koordinat.

**Syarat lulus (ditulis sebelum implementasi):** setelah menekan Hint, pemain baru bisa
menyebutkan arah langkah berikutnya dalam ≤ 5 detik tanpa dibantu, dan langkah yang ia ambil sama dengan hint.

## Catatan playtest (isi setelah tes dengan teman sekelas)

| Item | Catatan |
|---|---|
| Nama penguji | ............ |
| Tanggal | ............ |
| Tugas yang diberikan | "Mulai dari S, tekan Hint satu kali, lalu ikuti saran itu." |
| Aksi pertama penguji | ............ |
| Yang terjadi | ............ |
| Lulus syarat? (ya/tidak, waktu) | ............ |
| Revisi atau alasan mempertahankan desain | ............ |
| Tes ulang (jika ada revisi) | ............ |
