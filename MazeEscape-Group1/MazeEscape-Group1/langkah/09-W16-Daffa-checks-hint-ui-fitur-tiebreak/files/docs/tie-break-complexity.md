# Week 2–3 — Tie-break, Kebenaran, dan Kompleksitas

## Tie-break pada peta `S. / .E`

```
S.      (0,0) (0,1)
.E      (1,0) (1,1)
```

Dua rute terpendek sama-sama 2 langkah: lewat (1,0) atau lewat (0,1).

**Urutan A — atas, bawah, kiri, kanan (yang dipakai di kode)**

| Diambil | Queue setelah ekspansi | Parent baru |
|---|---|---|
| (0,0) | [(1,0), (0,1)] | (1,0)←(0,0), (0,1)←(0,0) |
| (1,0) | [(0,1), (1,1)] | (1,1)←(1,0) |
| (0,1) | [(1,1)] | — (1,1) sudah ditemukan, tidak ditimpa |
| (1,1) | exit, berhenti | |

Rute: (0,0) → (1,0) → (1,1). Hint pertama: **Down**, panjang **2**.

**Urutan B — kanan, bawah, kiri, atas**

| Diambil | Queue setelah ekspansi | Parent baru |
|---|---|---|
| (0,0) | [(0,1), (1,0)] | (0,1)←(0,0), (1,0)←(0,0) |
| (0,1) | [(1,0), (1,1)] | (1,1)←(0,1) |
| (1,0) | [(1,1)] | — |
| (1,1) | exit, berhenti | |

Rute: (0,0) → (0,1) → (1,1). Hint pertama: **Right**, panjang **2**.

**Kesimpulan:** panjang selalu sama (2), tetapi hint pertama bisa berbeda. Keduanya benar
karena sama-sama terpendek. Di game kami, urutan arah tetap (atas, bawah, kiri, kanan)
membuat hint **deterministik**: dari posisi yang sama selalu muncul saran yang sama.

## Mengapa BFS menjamin jumlah langkah minimum

- Setiap edge berbobot sama (1 langkah).
- Queue FIFO memproses kotak per **lapisan**: semua kotak berjarak *d* diambil sebelum kotak berjarak *d+1*.
- Kotak ditemukan pertama kali dari lapisan sebelumnya, jadi jaraknya saat ditemukan adalah jarak terpendek.
- Karena itu saat exit diambil, rantai parent-nya adalah rute dengan langkah minimum.

## Mengapa parent membentuk tree

Setiap kotak yang ditemukan (selain start) mendapat **tepat satu** parent dan parent itu
ditemukan lebih dulu. Tidak ada siklus karena parent tidak pernah ditimpa. Jadi relasi parent
adalah tree berakar di start yang mencakup semua kotak yang ditemukan.

## Kompleksitas

Misal **V** = jumlah kotak terbuka, **E** = jumlah edge legal tak berarah.

- Waktu **O(V + E)**: setiap kotak masuk dan keluar queue paling banyak sekali (ditandai saat ditemukan),
  dan setiap edge diperiksa dua kali (sekali dari tiap ujung). Pada grid 4 arah, E ≤ 2V,
  jadi praktisnya O(V). Rekonstruksi rute O(panjang rute) ≤ O(V).
- Ruang tambahan **O(V)**: `HashMap` parent hanya menyimpan kotak terbuka yang **ditemukan**,
  `ArrayDeque` paling banyak V kotak, dan list rute ≤ V.
  **Tidak ada array** yang dialokasikan untuk kotak dinding (berbeda dengan array persegi
  `rows × cols`, yang juga memakan tempat untuk dinding).
