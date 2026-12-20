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
- **NIM:** [253303621262]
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
- **NIM:** 253303621262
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

## Ã°Å¸â€œÂ¸ Dokumentasi 3 Screenshot Kondisi Jendela

* **Ukuran Awal (*Initial State*):**  
  ![Ukuran Awal](output_tp12_awal.png)

* **Jendela Dilebarkan (*Expanded Window*):**  
  ![Jendela Dilebarkan](output_tp12_lebar.png)

* **Jendela Dikecilkan (*Minimized Window / Scrollbar Tampak*):**  
  ![Jendela Dikecilkan](output_tp12_kecil.png)

---

## Ã°Å¸â€œÅ  Tabel Pengamatan Resize (Prediksi vs Hasil)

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



## TP14 Manajer Karakter Sprint #6

### Screenshot Pengujian Form

1. **Error Nama Kosong:** ![Error Nama Kosong](tp14-error-kosong.png)
2. **Error Nama Duplikat:** ![Error Nama Duplikat](tp14-error-duplikat.png)
3. **Sukses dengan Kartu Baru:** ![Sukses Kartu Baru](tp14-suksestersimpan-kartu.png)

### Tabel Uji Validasi (Bagian B)
| No | Input | Hasil Diharapkan | Hasil Nyata | Lapisan yang Menangkap |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Nama: `""`, Role: `WARRIOR`, Level: `1` | Ditolak: `"Nama wajib diisi"` | *(sesuai hasil uji)* | View (`validateName`) |
| 2 | Nama: `"   "`, Role: `WARRIOR`, Level: `1` | Ditolak: `"Nama wajib diisi"` | *(sesuai hasil uji)* | View (`validateName`) |
| 3 | Nama: `"Li"`, Role: `WARRIOR`, Level: `1` | Ditolak: `"Nama harus 3-20 karakter"` | *(sesuai hasil uji)* | View (`validateName`) |
| 4 | Nama: `"Gandalf  Putih"`, Role: `MAGE`, Level: `10` | Ditolak: `"Nama tidak boleh mengandung spasi ganda"` | *(sesuai hasil uji)* | View (`validateName`) |
| 5 | Nama: `"Hero123"`, Role: `WARRIOR`, Level: `1` | Ditolak: `"Nama hanya huruf dan spasi"` | *(sesuai hasil uji)* | View (`validateName`) |
| 6 | Nama duplikat (misal `"Arjuna"`), Role: `WARRIOR`, Level: `1` | Ditolak: `"Nama sudah dipakai"` | *(sesuai hasil uji)* | View (`validateName` / `isNameTaken`) |
| 7 | Nama: `"Merlin"`, Role: `MAGE`, Level: `65` | Ditolak: `"MAGE maksimal level 60"` | *(sesuai hasil uji)* | Model (`Character`) |
| 8 | Tambah karakter ke-21 saat sudah ada 20 karakter | Ditolak: `"Kapasitas karakter penuh (maksimal 20)"` | *(sesuai hasil uji)* | Model (`CharacterManager`) |

**Catatan Perbedaan & Perbaikan:**
* Jika ada baris dengan hasil nyata berbeda dari harapan, tulis di sini kasusnya, penyebabnya, dan perbaikan yang dilakukan (misalnya `[]` jika seluruh 8 kasus sudah sesuai harapan).

### Kompromi Sementara
Pada tahap ini, handler tombol simpan dan `Enter` pada `nameField` masih menggunakan `ActionListener` minimal yang memanggil `onSave()` secara langsung. Pemanggilan `manager.addCharacter(...)` juga masih dilakukan langsung dari `CharacterFormPanel` melalui objek `CharacterManager` yang diinjeksikan agar alur validasi dan pembaruan daftar cepat terhubung. Kompromi ini dipilih supaya fokus utama tetap pada kejelasan pemisahan aturan View vs. Model sebelum diperhalus pada iterasi berikutnya.

### Esai Bagian D (Google Docs)
[Link Google Docs Bagian D](https://docs.google.com/document/d/12qTgE9cTWLQBbtKdTEHmTZvPOyBmdu66WxyBiQsy-0Y/edit?usp=sharing)
