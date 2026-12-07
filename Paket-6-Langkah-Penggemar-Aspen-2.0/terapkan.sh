#!/usr/bin/env bash
# Pakai dari DALAM folder repo:
#   bash ../Paket-6-Langkah-Penggemar-Aspen/terapkan.sh 02
set -euo pipefail
paket="$(cd "$(dirname "$0")" && pwd)"
folder="$(ls -d "$paket"/langkah/"$1"-* 2>/dev/null | head -1)"
[ -n "$folder" ] || { echo "Langkah $1 tidak ditemukan."; exit 1; }
[ -f sources.txt ] || { echo "Jalankan dari dalam folder repo (yang berisi sources.txt)."; exit 1; }

echo "== Menerapkan $(basename "$folder")"
cp -R "$folder/files/." .
if [ -f "$folder/HAPUS_DARI_GIT.txt" ]; then
  while read -r p; do [ -n "$p" ] && git rm -r -q --cached --ignore-unmatch "$p"; done < "$folder/HAPUS_DARI_GIT.txt"
fi

echo "== Compile"
rm -rf out
javac --release 17 -d out "@sources.txt"

echo "== Checks"
java -cp out maze.Checks milestones
echo
echo "Selesai. Lanjutkan: git status, git add -A, git commit -F \"$folder/COMMIT_MESSAGE.txt\", git push"
