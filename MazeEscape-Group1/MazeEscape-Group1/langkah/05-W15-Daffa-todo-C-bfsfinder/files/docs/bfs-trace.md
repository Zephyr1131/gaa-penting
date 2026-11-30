# Week 2 — Trace BFS dan Kontrak `path`

## Kontrak `path(maze, from, to)`

- Rute berhasil berisi **kedua ujung** dalam urutan jalan; panjang langkah = `size() - 1`.
- `from == to` → list berisi satu kotak (0 langkah).
- Exit tidak terjangkau → list kosong.
- Semua state pencarian (queue, parent) dibuat **lokal** di setiap pemanggilan.

## Trace pada peta `S#E / ...`

Queue FIFO (`ArrayDeque`), penanda "discovered" = key di `Map<Cell, Cell> parent`.
Start ditandai dengan `parent(0,0) = (0,0)` sehingga tidak bisa ditemukan ulang.
Urutan tetangga: atas, bawah, kiri, kanan.

| Diambil | Tetangga diperiksa | Queue setelah ekspansi | Parent dicatat |
|---|---|---|---|
| (0,0) | (1,0) | [(1,0)] | (1,0) ← (0,0) |
| (1,0) | (0,0) sudah, (1,1) | [(1,1)] | (1,1) ← (1,0) |
| (1,1) | (1,0) sudah, (1,2) | [(1,2)] | (1,2) ← (1,1) |
| (1,2) | (0,2), (1,1) sudah | [(0,2)] | (0,2) ← (1,2) |
| (0,2) | — exit diambil, berhenti | | |

Rekonstruksi dari exit mengikuti parent: (0,2) → (1,2) → (1,1) → (1,0) → (0,0),
lalu dibalik → **(0,0), (1,0), (1,1), (1,2), (0,2)** = 4 langkah (sama dengan detour di Week 1).
Hint dari start = index 1 = **(1,0)** (ke bawah).

## Mengapa ditandai saat *ditemukan*, bukan saat *diambil*?

Pada peta yang punya loop (misal `S. / .E`), dua kotak bisa menemukan tetangga yang sama.

- Jika parent **ditimpa**, rantai parent bisa menunjuk ke kotak dari lapisan yang lebih jauh,
  sehingga rute yang direkonstruksi bisa lebih panjang dari terpendek.
- Jika baru ditandai **saat diambil**, satu kotak bisa masuk queue berkali-kali
  (boros, dan pada graph besar jumlahnya meledak); start bahkan bisa ditemukan ulang lewat siklus.

Dengan menandai saat ditemukan dan tidak pernah menimpa parent, setiap kotak masuk queue
paling banyak sekali dan parent-nya selalu berasal dari lapisan BFS sebelumnya.
