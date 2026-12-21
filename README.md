# Character Manager - TP3 (Java Visual SIH-6406)

## Deskripsi Singkat
Aplikasi berbasis console Java berorientasi objek (OOP) ini dirancang untuk mengelola data karakter game (seperti Warrior, Mage, Archer, dan Rogue). Proyek ini mengimplementasikan konsep enkapsulasi, validasi state objek menggunakan exception, serta manajemen atribut lanjutan termasuk poin nyawa (`hitPoints`), kekuatan serangan (`attackPower`), dan energi sihir (`mana`).
![Screenshot](output_TP3.png)

## Struktur Folder Project
```text
CharacterManager/
|-- src/
|   |-- com/
|   |   |-- unpri/
|   |   |   |-- charactermanager/
|   |   |   |   |-- Main.java
|   |   |   |   |-- model/
|   |   |   |   |-- service/
|   |   |   |   |-- view/
|-- out/
|-- README.md
```

## Informasi Mahasiswa & Link Laporan
- **Nama Lengkap:** [Micka Engelica Pasaribu]
- **NIM:** [253303621226]
- **Link Google Docs Analisis Desain:** (https://docs.google.com/document/d/1yrO1K-XPf3lqHpAszVR-DR-0uy27xzLEABE_1up2ERs/edit?usp=sharing)



# Character Manager - TP5 (Java Visual SIH-6406)

## Character Manager Sprint #2

**CharacterManager, Analytics & Object Reference**

### A. Deskripsi Proyek

Character Manager merupakan aplikasi berbasis Java yang digunakan untuk mengelola data karakter game. Aplikasi menerapkan konsep Object-Oriented Programming (OOP), encapsulation, object reference, validasi data, serta pengelolaan koleksi karakter menggunakan ArrayList.

Tipe karakter yang tersedia:

- WARRIOR
- MAGE
- ARCHER
- ROGUE

### B. Implementasi Core CharacterManager

Class `CharacterManager` menyediakan beberapa method utama:

| Method | Fungsi |
|---|---|
| `addCharacter()` | Menambahkan karakter dan menolak nama duplikat. |
| `findByName()` | Mencari karakter berdasarkan nama tanpa membedakan huruf besar dan kecil. |
| `removeCharacter()` | Menghapus karakter berdasarkan nama. |
| `getTotalCharacters()` | Mengembalikan jumlah karakter. |
| `getAllCharacters()` | Mengembalikan salinan daftar karakter, bukan ArrayList asli. |

Validasi duplikat dilakukan melalui method `equals()` pada class `Character`, sehingga nama seperti `Arjuna` dan `arjuna` dianggap sama.

### C. Mini-Challenge dan Fitur Analitik

Dua method mini-challenge yang diimplementasikan:

1. `getAverageLevel()` menghitung rata-rata level seluruh karakter. Jika daftar kosong, method mengembalikan `0.0` sehingga tidak terjadi pembagian dengan nol.
2. `findByType(CharacterType type)` mencari seluruh karakter berdasarkan tipe dan mengembalikan hasil dalam bentuk `ArrayList<Character>`.

**Fitur mandiri: `renameCharacter(oldName, newName)`**

Fitur ini digunakan untuk mengubah nama karakter. Sebelum mengubah nama, program memeriksa apakah karakter lama tersedia dan apakah nama baru sudah digunakan.

Fitur ini menjaga konsistensi data dengan mencegah bentrokan nama. Method mengembalikan `true` jika perubahan berhasil dan `false` jika gagal. Method ini juga didokumentasikan menggunakan Javadoc.

### D. Bukti Pengujian Program

Pengujian dilakukan melalui `Main.java`, meliputi:

- Penambahan karakter.
- Penolakan nama duplikat.
- Pencarian karakter.
- Penghapusan karakter.
- Perhitungan rata-rata level.
- Pencarian karakter berdasarkan tipe.
- Eksperimen defensive copy dengan mengosongkan salinan daftar.
- Pengujian daftar kosong.
- Pengujian fitur `renameCharacter()`.

#### Screenshot output sebelumnya

![Screenshot output sebelumnya](TP5/output_TP5.png)

#### Screenshot output setelah perbaikan

![Screenshot output setelah perbaikan](TP5/output_TP5_perbaikan.png)

**Bukti defensive copy:** Setelah daftar hasil `getAllCharacters()` dikosongkan menggunakan `clear()`, jumlah karakter dalam `CharacterManager` tetap 3. Hal ini membuktikan bahwa method mengembalikan salinan daftar, bukan referensi ArrayList asli.

### E. Struktur Folder Project

```text
TP5/
|-- README.md
|-- output_TP5.png
|-- output_TP5_perbaikan.png
+-- src/
    +-- com/
        +-- unpri/
            +-- charactermanager/
                |-- Main.java
                |-- model/
                |   |-- Character.java
                |   +-- CharacterType.java
                +-- service/
                    +-- CharacterManager.java
```

### F. Informasi Mahasiswa dan Laporan Analisis

- **Nama:** Micka Engelica Pasaribu
- **NIM:** 253303621226
- **Link Google Docs Analisis Bagian D:**

[Google Docs Analisis TP5](https://docs.google.com/document/d/1-GuGZEAAyOIBXSY1C3hpibQm1w-c5SSQMT14Mx1MH-o/edit?usp=sharing)

Laporan Google Docs membahas lima pertanyaan mengenai object reference, primitive value, static variable, method `equals()`, dan risiko pengembalian referensi ArrayList asli.

# Character Manager - Sprint #3 (TP8)

## Deskripsi Proyek
Sprint #3 (TP8) ini merupakan transisi besar dari aplikasi berbasis console (TP1-TP5) menuju aplikasi berbasis **GUI (Graphical User Interface)** menggunakan **Java Swing** serta menerapkan standar arsitektur **MVC (Model-View-Controller)**.

## Screenshot Aplikasi (MainWindow)
- **Kondisi Awal (5 Karakter):**
  ![Screenshot Awal](output_sebelum_diubah_TP8.png)
- **Kondisi Setelah Perubahan (6 Karakter & Statistik Berubah):**
  ![Screenshot Perubahan](output_setelah_diubah_TP8.png)

## Alur Aliran Data (MVC)
Aliran data dalam aplikasi ini berjalan secara terstruktur:
1. `Main.java` menginisialisasi **Model** (`Character`) dan **Service/Controller** (`CharacterManager`).
2. `CharacterManager` mengelola kumpulan data karakter di dalam *ArrayList* dengan enkapsulasi yang aman.
3. `MainWindow` (**View**) meminta data dari `CharacterManager` melalui *looping* dinamis dan menampilkan antarmuka grafis ke pengguna secara aman di dalam *Event Dispatch Thread* (`SwingUtilities.invokeLater`).

## Daftar Karakter
1. **Arjuna** - Type: `WARRIOR`, Level: 5 (Karakter pejuang utama)
2. **Merlin** - Type: `MAGE`, Level: 3 (Karakter penyihir pengendali mana)
3. **Robin** - Type: `ARCHER`, Level: 4 (Karakter pemanah jarak jauh)
4. **Gatotkaca** - Type: `WARRIOR`, Level: 7 (Karakter tank penahan serangan tinggi)
5. **Shadow** - Type: `ROGUE`, Level: 6 (Karakter assassin gesit)
6. **Zilong** - Type: `WARRIOR`, Level: 10 (Karakter pejuang tambahan level tinggi)

## Tautan Analisis Desain (Google Docs)
Analisis mendalam mengenai GUI, *Event-Driven*, dan prinsip arsitektur MVC dapat diakses melalui tautan berikut:
[Google Docs - Analisis GUI & MVC TP8](https://docs.google.com/document/d/15R7Eg3ea84QBOFNA2BMvkpym7Gk6FiCPGKG7yd8zrJ8/edit?usp=sharing)



## TP10: Character Manager Sprint #4 (Theming, Component Properties & MVC Analysis)

### A. Screenshot Aplikasi

**Screenshot Sebelum Perubahan (v0.3):**

![Screenshot Sebelum v0.3](./output_sebelum_diubah_TP8.png)

**Screenshot Sesudah Perubahan (v0.4 - AppTheme):**

![Screenshot Sesudah v0.4](./output_TP10.png)

### B. Implementasi AppTheme

Pada Sprint #4, saya membuat kelas `AppTheme.java` di package `view` untuk mengelola tampilan aplikasi secara terpusat.

Implementasi ini mencakup:
- Konstanta warna utama, warna latar belakang, warna teks, warna status, dan warna khusus setiap role.
- Font aplikasi menggunakan logical font `Sans Serif`, sehingga tampilan lebih kompatibel dengan berbagai sistem operasi.
- Konstanta border dan beberapa method pembentuk border.
- Method `colorFor(CharacterType type)` untuk menentukan warna kartu berdasarkan tipe karakter.

### C. Penerapan Theming pada MainWindow

Kelas `MainWindow.java` menggunakan konstanta dan method dari `AppTheme` untuk mengatur warna, font, dan border komponen. Dengan demikian, pengaturan tampilan tidak tersebar di berbagai bagian kode.

Karakter dengan level minimal 5 ditampilkan menggunakan teks tebal dan warna emas. Batas level tersebut disimpan dalam konstanta `HIGH_LEVEL_THRESHOLD`, sehingga nilainya mudah dikelola dan tidak ditulis berulang kali sebagai angka langsung.

Jendela aplikasi menggunakan `pack()` agar ukuran jendela menyesuaikan ukuran preferensi komponen.

### D. Dua Properti Komponen Tambahan

1. **Tooltip (`setToolTipText()`)**

   Properti ini digunakan pada kartu karakter untuk menampilkan informasi nama, role, dan level ketika kursor diarahkan ke kartu. Tooltip membantu pengguna memperoleh informasi tambahan tanpa memenuhi tampilan utama.

2. **Border khusus role (`setBorder()`)**

   Setiap kartu karakter memiliki border dengan warna berbeda berdasarkan role. Properti ini membuat kategori karakter lebih mudah dibedakan secara visual dan memperkuat konsistensi tampilan aplikasi.

Selain itu, `setOpaque(true)` diterapkan pada kartu agar warna latar belakang komponen Swing dapat ditampilkan.

### E. Alasan Warna Disimpan di AppTheme, Bukan Character

Warna merupakan bagian dari tanggung jawab tampilan antarmuka sehingga pengaturannya ditempatkan di kelas `AppTheme` pada layer View, bukan di kelas `Character` pada layer Model. Kelas `Character` seharusnya hanya menyimpan data dan aturan yang berkaitan dengan karakter, seperti nama, tipe, dan level. Jika warna dimasukkan ke dalam Model, Model akan bergantung pada detail presentasi dan dapat menimbulkan ketergantungan terhadap pustaka GUI. Dengan memisahkan keduanya, tampilan dapat diubah tanpa harus mengubah struktur data karakter, sehingga prinsip pemisahan tanggung jawab dalam arsitektur MVC tetap terjaga.

### F. Link Google Docs Analisis

[Google Docs - Analisis TP10](https://docs.google.com/document/d/1RxpGbGyFrAPlwNqKqCyKHcAZr1LCiqrgrbmHHJVzlfQ/edit?usp=sharing)



# TP12 - Layout Management dan Panel Bersarang (Sprint #5)

## Penjelasan Struktur Panel Bersarang

    +-------------------------------------------------------------------+
    |                        NORTH: Header Panel                        |
    +---------------------------------------------------+---------------+
    |                                                   |               |
    |                                                   |  EAST:        |
    |                  CENTER:                          |  Legenda      |
    |              JScrollPane                          |  Role         |
    |         (Panel Daftar Karakter)                   |  (BoxLayout   |
    |                                                   |   Y_AXIS)     |
    |                                                   |               |
    +---------------------------------------------------+---------------+
    |                  SOUTH: Action Panel (FlowLayout)                 |
    |             [Tambah Karakter] [Refresh Data] [Filter Role]        |
    +---------------------------------------------------+---------------+
    |  SOUTH: Status Bar (BorderLayout)                                 |
    |  Status: Berjalan Normal | Total Karakter: 14                v0.5 |
    +---------------------------------------------------+---------------+

---

## ÃƒÆ’Ã†â€™Ãƒâ€šÃ‚Â°ÃƒÆ’Ã¢â‚¬Â¦Ãƒâ€šÃ‚Â¸ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â‚¬Å¡Ã‚Â¬Ãƒâ€¦Ã¢â‚¬Å“ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¸ Dokumentasi 3 Screenshot Kondisi Jendela

* **Ukuran Awal (*Initial State*):**
  ![Ukuran Awal](output_tp12_awal.png)

* **Jendela Dilebarkan (*Expanded Window*):**
  ![Jendela Dilebarkan](output_tp12_lebar.png)

* **Jendela Dikecilkan (*Minimized Window / Scrollbar Tampak*):**
  ![Jendela Dikecilkan](output_tp12_kecil.png)

---

## ÃƒÆ’Ã†â€™Ãƒâ€šÃ‚Â°ÃƒÆ’Ã¢â‚¬Â¦Ãƒâ€šÃ‚Â¸ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â‚¬Å¡Ã‚Â¬Ãƒâ€¦Ã¢â‚¬Å“ÃƒÆ’Ã¢â‚¬Â¦Ãƒâ€šÃ‚Â  Tabel Pengamatan Resize (Prediksi vs Hasil)

| Kondisi Jendela | Prediksi Perilaku Layout | Hasil Pengamatan Aktual |
| :--- | :--- | :--- |
| **Ukuran Awal** | Header di `NORTH`, daftar kartu karakter di `CENTER`, legenda di `EAST`, panel tombol aksi dan status bar di `SOUTH` tampil proporsional. | Sesuai prediksi, seluruh komponen tertata rapi pada wilayah *BorderLayout* masing-masing. |
| **Dilebarkan** | Area daftar karakter dan header meregang secara horizontal, sementara panel legenda di `EAST` mempertahankan lebar tetapnya. | Sesuai prediksi, layout responsif secara konsisten tanpa ada komponen yang rusak. |
| **Dikecilkan** | Area daftar menyempit dan `JScrollPane` otomatis mengaktifkan bilah gulir (*scrollbar*) vertikal dan horizontal. | Sesuai prediksi, *scrollbar* aktif dengan sempurna sehingga seluruh konten data tetap dapat diakses. |

---

## Penjelasan Struktur Panel Bersarang
Aplikasi ini menerapkan arsitektur panel bersarang (*nested panels*) berbasis **`BorderLayout`** sebagai kerangka utama kontainer `JFrame`. Pada wilayah `CENTER`, daftar kartu karakter dibungkus oleh `JPanel` berorientasi vertikal (`BoxLayout`) yang dimasukkan ke dalam **`JScrollPane`** untuk menyediakan fitur pengguliran otomatis. Wilayah `EAST` menampung panel legenda tipe karakter menggunakan `BoxLayout` (sumbu `Y_AXIS`), sedangkan wilayah `SOUTH` mengintegrasikan panel tombol kontrol ber-layout **`FlowLayout`** dan bar status ber-layout **`BorderLayout`**. Desain hirarki ini memastikan setiap bagian antarmuka mengelola tata letaknya secara terisolasi, rapi, dan fleksibel.

---

## Alasan Panel Tambahan dan Layout yang Ditolak

* **Panel Tambahan & Layout Dipilih (`FlowLayout`):**
  Saya menambahkan panel tombol aksi (*placeholder*) di wilayah `SOUTH` tepat di atas bar status menggunakan **`FlowLayout`**. Layout ini dipilih karena sangat ideal untuk menyusun tombol kontrol secara horizontal di tengah secara alami tanpa memaksakan ukuran tombol menjadi melar secara kaku.
* **Layout yang Ditolak (`GridLayout`):**
  Saya menolak penggunaan `GridLayout` untuk panel tombol aksi ini karena `GridLayout` akan memaksa setiap tombol memiliki ukuran lebar dan tinggi yang seragam serta meregang penuh memenuhi area kontainer, sehingga tampilannya terlihat tidak proporsional dan kurang natural.

---

## Link Google Docs (Analisis Bagian D)

Tautan dokumentasi analisis lengkap (Bagian D - minimal 500 kata):
 **[Link Google Docs Analisis Layout & MVC TP12](https://docs.google.com/document/d/1PG-sFx65DJDcDHFUAvyF3hKqsU9fOQjgY-5h5yJhGjA/edit?usp=sharing)**

## TP14: Character Manager Sprint #6
### Form Input, Validation & MVC Analysis

**Mata Kuliah:** Java Visual Programming
**Nama:** Micka Engelica Pasaribu
**NIM:** 253303621226

---

### A. Form Input dan Validasi

Form input diimplementasikan pada class `CharacterFormPanel` dalam package `view`.

Komponen form:
- `JTextField` untuk memasukkan nama karakter.
- `JComboBox<CharacterType>` untuk memilih role.
- `JSpinner` untuk menentukan level karakter dengan rentang 1-99.
- Tombol simpan dan pesan validasi.

Validasi nama dilakukan melalui method `validateName()` dengan urutan pemeriksaan:
1. Kelengkapan nama.
2. Panjang nama, minimal 3 dan maksimal 20 karakter.
3. Format nama, hanya huruf dan spasi.
4. Larangan penggunaan spasi ganda.
5. Pemeriksaan nama duplikat melalui `CharacterManager.isNameTaken()`.

Nama dibersihkan menggunakan `trim()` sebelum diproses. JSpinner menggunakan `commitEdit()` agar nilai yang sedang diketik diperiksa sebelum disimpan.

Jika input tidak valid, aplikasi menampilkan pesan kesalahan pada form, mengubah border komponen menjadi merah, dan mengembalikan fokus ke komponen yang perlu diperbaiki. Border awal dipulihkan setelah pesan kesalahan dibersihkan.

Class `Character` juga melakukan validasi mandiri melalui `IllegalArgumentException` untuk nama kosong, role null, dan level di luar rentang 1-99.

### B. Mini-Challenge dan Dua Aturan Tambahan

**Mini-Challenge: batas level MAGE**

Model menerapkan aturan bahwa karakter dengan role `MAGE` tidak boleh memiliki level lebih dari 60. Jika aturan dilanggar, constructor `Character` menghasilkan `IllegalArgumentException` dengan pesan:

`MAGE maksimal level 60`

**Dua aturan tambahan yang diterapkan:**

1. **Nama tidak boleh mengandung spasi ganda**
   - Layer: View.
   - Diperiksa melalui `validateName()` pada `CharacterFormPanel`.
   - Tujuan: menjaga format nama agar konsisten dan mudah dibaca.

2. **Jumlah karakter maksimal 20**
   - Layer: Model/Service.
   - Diterapkan pada `CharacterManager`.
   - Tujuan: membatasi jumlah karakter yang dapat disimpan dalam aplikasi.

**Pemisahan tanggung jawab:**
- Model (`Character` dan `CharacterType`) mengelola data dan aturan karakter.
- Service (`CharacterManager`) mengelola koleksi, pemeriksaan nama duplikat, dan kapasitas karakter.
- View (`CharacterFormPanel` dan `MainWindow`) menangani komponen antarmuka dan interaksi pengguna.

Model dan Service tidak menggunakan import Swing maupun AWT.

### C. Integrasi MVC dan Dokumentasi Pengujian

Setelah karakter berhasil disimpan, callback dari `CharacterFormPanel` memanggil `refreshList()` pada `MainWindow`.

Method `refreshList()`:
- Mengambil data terbaru dari `CharacterManager`.
- Memperbarui daftar kartu karakter.
- Memperbarui jumlah karakter.
- Memperbarui rata-rata level.
- Memanggil `revalidate()` dan `repaint()` agar perubahan langsung terlihat.

#### Screenshot pengujian

**1. Validasi nama kosong**

![Error Nama Kosong](screenshots/tp14-error-kosong.png)

**2. Validasi nama duplikat**

![Error Nama Duplikat](screenshots/tp14-error-duplikat.png)

**3. Berhasil menyimpan karakter dan menampilkan kartu baru**

![Sukses Menyimpan Karakter](screenshots/tp14-suksestersimpan-kartu.png)

#### Tabel pengujian

| No. | Input / Skenario | Hasil yang Diharapkan | Hasil Aktual | Layer |
|---|---|---|---|---|
| 1 | Nama kosong | Nama wajib diisi | Nama wajib diisi | View |
| 2 | Nama hanya berisi spasi | Nama ditolak | Nama ditolak | View |
| 3 | Nama kurang dari 3 karakter | Nama ditolak | Nama ditolak | View |
| 4 | Nama mengandung spasi ganda | Nama tidak boleh mengandung spasi ganda | Nama tidak boleh mengandung spasi ganda | View |
| 5 | Nama mengandung angka | Nama ditolak | Nama ditolak | View |
| 6 | Menggunakan nama karakter yang sudah ada | Nama sudah dipakai | Nama sudah dipakai | Model / Service |
| 7 | MAGE dengan level 65 | MAGE maksimal level 60 | MAGE maksimal level 60 | Model |
| 8 | Menambahkan karakter ke-21 | Kapasitas karakter penuh | Kapasitas karakter penuh | Model / Service |

Pengujian tambahan:

- MAGE dengan level 60 berhasil disimpan.
- Karakter Ragnar dengan role WARRIOR dan level 10 berhasil disimpan.
- Karakter Morgana dengan role MAGE dan level 60 berhasil disimpan.

Seluruh hasil aktual pada pengujian di atas sesuai dengan hasil yang diharapkan. Pada pemeriksaan awal, beberapa validasi dan pembaruan daftar karakter belum lengkap. Perbaikan dilakukan pada validasi nama, batas level MAGE, pemeriksaan nama duplikat, batas kapasitas, dan pembaruan tampilan setelah penyimpanan.

#### Kompromi sementara

Pada sprint ini, ActionListener digunakan secara langsung untuk menangani tombol simpan dan aksi Enter agar interaksi form dapat berjalan sesuai kebutuhan tugas.
CharacterFormPanel juga memanggil CharacterManager secara langsung untuk menyimpan karakter.
Pendekatan tersebut digunakan sebagai implementasi sementara agar proses input dan validasi dapat diselesaikan dalam ruang lingkup sprint.
Pada pengembangan berikutnya, alur tersebut dapat dipisahkan melalui Controller agar tanggung jawab View dan Model menjadi lebih terstruktur.

### D. Analisis MVC

Dokumen analisis Bagian D:

https://docs.google.com/document/d/12qTgE9cTWLQBbtKdTEHmTZvPOyBmdu66WxyBiQsy-0Y/edit?usp=sharing

Dokumen referensi TP14:

https://docs.google.com/document/d/1yrO1K-XPf3lqHpAszVR-DR-0uy27xzLEABE_1up2ERs/edit?usp=sharing

### Kesimpulan

TP14 telah dilengkapi dengan validasi input, aturan bisnis pada Model dan Service, integrasi pembaruan daftar karakter, serta dokumentasi pengujian.
