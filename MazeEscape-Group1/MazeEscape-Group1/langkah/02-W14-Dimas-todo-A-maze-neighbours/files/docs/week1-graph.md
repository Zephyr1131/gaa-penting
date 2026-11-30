# Week 1 — Peta sebagai Graph

Setiap kotak terbuka (termasuk `S` dan `E`) adalah **vertex**. Dua vertex dihubungkan
**edge tak berarah** jika satu langkah atas/bawah/kiri/kanan menghubungkan keduanya.
Koordinat `(row, col)` mulai dari 0; turun = row bertambah.

## Peta latihan

```
S#E
...
```

| Vertex | Simbol | Tetangga (urutan atas, bawah, kiri, kanan) |
|---|---|---|
| (0,0) | S | (1,0) |
| (0,2) | E | (1,2) |
| (1,0) | . | (0,0), (1,1) |
| (1,1) | . | (1,0), (1,2) |
| (1,2) | . | (0,2), (1,1) |

- Jumlah vertex: **5**, jumlah edge: **4** → (0,0)–(1,0), (1,0)–(1,1), (1,1)–(1,2), (1,2)–(0,2).
- Satu-satunya tetangga (0,0) adalah (1,0). Kotak (0,1) adalah dinding, jadi bukan vertex.
- Kotak yang berjarak **dua langkah** dari entrance: **(1,1)**.
- Jalan dari start ke exit: (0,0) → (1,0) → (1,1) → (1,2) → (0,2) = **4 langkah** (memutar).

```
(0,0)S       (0,2)E
  |            |
(1,0) —— (1,1) —— (1,2)
```

## Keputusan desain TODO A

- Urutan arah tetap: **atas, bawah, kiri, kanan** (`Maze.DIRECTIONS`).
- Kandidat dibuat dengan `Cell.offset`, lalu disaring dengan `Maze.open`.
- Origin berupa dinding atau di luar batas → list kosong.
- Karena `open` simetris, setiap edge berlaku dua arah (dicek di `Checks.todoA`).

## Keputusan desain TODO B

- `move` ditolak jika: sudah menang, langkah diagonal/lompat (|dr|+|dc| ≠ 1), atau tujuan bukan tetangga legal.
- Langkah yang diterima: posisi diperbarui dan `moves` bertambah **tepat satu**.
- Mencoba keluar dari exit setelah menang: `won()` sudah true → `move` mengembalikan `false`, state tidak berubah.
