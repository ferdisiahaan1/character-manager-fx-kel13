# Character Manager FX v0.7 — Kelompok 13

Migrasi **Character Manager** dari Java Swing (`v0.6`) ke JavaFX + FXML (`v0.7`).  
Mata Kuliah **Java Visual (SIH-6406)** · Universitas Prima Indonesia (UNPRI) — Prodi Sistem Informasi.

---

## Anggota dan Peran

| Nama | NIM | Peran | Username GitHub | Branch |
|------|-----|-------|-----------------|--------|
| Ferdi Wilson Herwansyah | 253303621227 | Model Manager      | `ferdisiahaan1`          | `feature/model`      |
| Alyka Shakira Lubis     | 253303621239 | View Manager       | `alyka19`                | `feature/view`       |
| Johanes Noel Simbolon   | 253303621218 | Controller Manager | `johanessimbolon97-afk`  | `feature/controller` |

---

## Teknologi
- Java 17 / JDK 21
- JavaFX 21
- Apache Maven
- Scene Builder
- Visual Studio Code

---

## Cara Menjalankan

```bash
git clone https://github.com/ferdisiahaan1/character-manager-fx-kel13.git
cd character-manager-fx-kel13
mvn javafx:run
```

---

## Struktur Project

```text
src/
├── main/
│   ├── java/com/unpri/charactermanager/
│   │   ├── CharacterManagerApp.java
│   │   ├── model/       # Model Manager (Ferdi Wilson Herwansyah)
│   │   └── view/        # CharacterController — Controller Manager (Johanes Noel Simbolon)
│   └── resources/com/unpri/charactermanager/view/
│       └── CharacterView.fxml   # View Manager (Alyka Shakira Lubis)
└── docs/                # Dokumentasi screenshot aplikasi
```

---

## Alur MVC (Tombol Simpan)

```text
View (klik Simpan) -> Controller.handleSave() -> Model.addCharacter()
-> Controller.refreshList() -> View (kartu dan bar status diperbarui)
```

---

## Screenshot

![Aplikasi kosong](docs/01-kosong.png)
![Aplikasi berisi data](docs/02-data.png)
![Pesan error validasi](docs/03-error.png)
![Scene Builder](docs/04-scene-builder.png)

---

## Bukti Model Bersih

Perintah pengecekan dependensi UI pada package `model`:

```bash
grep -rn "javafx\|javax.swing" src/main/java/com/unpri/charactermanager/model
```

Hasil:
```text
(kosong)
```

---

## Tabel Uji

| No | Input | Hasil diharapkan | Hasil nyata | Lapisan yang menangkap |
| --- | --- | --- | --- | --- |
| 1 | Nama kosong lalu klik Simpan | Pesan "Nama wajib diisi" | Muncul pesan error `Nama wajib diisi` dan daftar karakter tidak bertambah | Controller |
| 2 | Level 0 | Pesan level tidak valid (1-99) | Spinner membatasi nilai level di rentang 1–99 sehingga tidak bisa bernilai 0 | View (Spinner) |
| 3 | Level 100 | Pesan level tidak valid (1-99) | Spinner membatasi nilai level di rentang 1–99 sehingga tidak bisa bernilai 100 | View (Spinner) |
| 4 | Nama duplikat | Pesan "Nama karakter sudah digunakan" | Menolak penyimpanan nama karakter yang sudah ada dan menampilkan pesan error | Controller |
| 5 | Tipe belum dipilih (`null`) | Pesan "Pilih tipe karakter" | Menampilkan pesan validasi jika tipe karakter belum dipilih | Controller |
| 6 | Input valid (Nama, Tipe, Level 1-99) lalu klik Simpan | Kartu karakter tampil & status bar terbarui | Kartu karakter baru muncul di Daftar Karakter, pesan `Tersimpan: <nama>` tampil, serta badge jumlah dan rata-rata level ikut terbarui | Controller |
| 7 | Klik tombol Reset | Field input dan pesan kembali kosong | Field input, pilihan tipe, dan pesan kembali ke kondisi awal | Controller |
| 8 | Tambah lebih dari 1 karakter | `countLabel` & `avgLevelLabel` terhitung akurat | Jumlah karakter (`N karakter` / `Total: N karakter`) dan rata-rata level terhitung dan terbarui sesuai data | Controller |
| 9 | Tekan Enter di `nameField` | Menjalankan `#handleSave` otomatis | Aksi simpan langsung terpanggil seperti menekan tombol Simpan | View (FXML) |
| 10 | Klik tombol Hapus pada kartu karakter | Kartu karakter terhapus & status bar terbarui | Kartu karakter terhapus dari daftar serta jumlah dan rata-rata level menyesuaikan | Controller |

---

## Kolaborasi Git
- **Merge strategy:** `[Squash and merge / Merge commit]`
- **Pull Request yang sudah merged:**
  - [PR #1 — Judul PR Model](https://github.com/ferdisiahaan1/character-manager-fx-kel13/pull/1)
  - [PR #2 — Judul PR View](https://github.com/ferdisiahaan1/character-manager-fx-kel13/pull/2)
  - [PR #3 — Judul PR Controller](https://github.com/ferdisiahaan1/character-manager-fx-kel13/pull/3)

---

## Pembagian Kerja
- **Ferdi Wilson Herwansyah (Model Manager):** Merancang dan memigrasikan logika domain murni (`Character`, `CharacterType`, `CharacterManager`) tanpa dependensi UI, serta menambahkan perhitungan `getAverageLevel()`.
- **Alyka Shakira Lubis (View Manager):** Mendesain antarmuka JavaFX menggunakan Scene Builder pada `CharacterView.fxml` beserta penetapan `fx:id` dan event handler sesuai kontrak.
- **Johanes Noel Simbolon (Controller Manager):** Menghubungkan komponen FXML dengan lapisan Model pada `CharacterController`, menangani validasi input, pembaruan kartu karakter, serta pembaruan status bar.

---

## Analisis Individu (Google Docs, Bagian E di AP22)
- **Ferdi Wilson Herwansyah:** [https://docs.google.com/document/d/1SyE7SaiWx0i2vWQLnqQF88bOiBzz3goFMxtPN8swelA/edit?usp=sharing]
- **Alyka Shakira Lubis:** [https://docs.google.com/document/d/1t5GSVKjjLVWwEJPVMhJvBN63prg_lssp8-8SWa8mRaQ/edit?usp=sharing]
- **Johanes Noel Simbolon:** [https://docs.google.com/document/d/1pjlTTB8XJE1XsGF4xbUqHlSjiZIfVdWe4_UpJsCThJM/edit?usp=sharing]
