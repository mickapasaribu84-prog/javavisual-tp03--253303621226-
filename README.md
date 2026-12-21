# TP10: Character Manager Sprint #4
## Theming, Component Properties & MVC Analysis

## A. Screenshot Aplikasi

### Screenshot Sebelum Perubahan (v0.3)

![Screenshot Sebelum v0.3](./output_sebelum_diubah_TP8.png)

### Screenshot Sesudah Perubahan (v0.4 - AppTheme)

![Screenshot Sesudah v0.4](./output_TP10.png)

## B. Implementasi AppTheme

Pada Sprint #4, saya membuat kelas `AppTheme.java` di package `view` untuk mengelola tampilan aplikasi secara terpusat.

Implementasi ini mencakup:

- Konstanta warna utama, warna latar belakang, warna teks, warna status, dan warna khusus setiap role.
- Font aplikasi menggunakan logical font `Sans Serif`, sehingga tampilan lebih kompatibel dengan berbagai sistem operasi.
- Konstanta border dan beberapa method pembentuk border.
- Method `colorFor(CharacterType type)` untuk menentukan warna kartu berdasarkan tipe karakter.

## C. Penerapan Theming pada MainWindow

Kelas `MainWindow.java` menggunakan konstanta dan method dari `AppTheme` untuk mengatur warna, font, dan border komponen. Dengan demikian, pengaturan tampilan tidak tersebar di berbagai bagian kode.

Karakter dengan level minimal 5 ditampilkan menggunakan teks tebal dan warna emas. Batas level tersebut disimpan dalam konstanta `HIGH_LEVEL_THRESHOLD`, sehingga nilainya mudah dikelola dan tidak ditulis berulang kali sebagai angka langsung.

Jendela aplikasi menggunakan `pack()` agar ukuran jendela menyesuaikan ukuran preferensi komponen.

## D. Dua Properti Komponen Tambahan

1. **Tooltip (`setToolTipText()`)**

   Properti ini digunakan pada kartu karakter untuk menampilkan informasi nama, role, dan level ketika kursor diarahkan ke kartu. Tooltip membantu pengguna memperoleh informasi tambahan tanpa memenuhi tampilan utama.

2. **Border khusus role (`setBorder()`)**

   Setiap kartu karakter memiliki border dengan warna berbeda berdasarkan role. Properti ini membuat kategori karakter lebih mudah dibedakan secara visual dan memperkuat konsistensi tampilan aplikasi.

Selain itu, `setOpaque(true)` diterapkan pada kartu agar warna latar belakang komponen Swing dapat ditampilkan.

## E. Alasan Warna Disimpan di AppTheme, Bukan Character

Warna merupakan bagian dari tanggung jawab tampilan antarmuka sehingga pengaturannya ditempatkan di kelas `AppTheme` pada layer View, bukan di kelas `Character` pada layer Model.

Kelas `Character` seharusnya hanya menyimpan data dan aturan yang berkaitan dengan karakter, seperti nama, tipe, dan level. Jika warna dimasukkan ke dalam Model, Model akan bergantung pada detail presentasi dan dapat menimbulkan ketergantungan terhadap pustaka GUI.

Dengan memisahkan keduanya, tampilan dapat diubah tanpa harus mengubah struktur data karakter, sehingga prinsip pemisahan tanggung jawab dalam arsitektur MVC tetap terjaga.

## F. Link Google Docs Analisis

[Google Docs - Analisis TP10](https://docs.google.com/document/d/1RxpGbGyFrAPlwNqKqCyKHcAZr1LCiqrgrbmHHJVzlfQ/edit?usp=sharing)

## G. Perbaikan Berdasarkan Feedback Dosen (Remedial AP13)

Berdasarkan feedback dosen, dilakukan pemeriksaan dan penyempurnaan implementasi TP10 pada aspek theming dan component properties.

Perbaikan yang diterapkan dan diverifikasi meliputi:

1. **Sentralisasi warna:** AppTheme menyediakan lebih dari tiga konstanta warna, termasuk warna utama, latar belakang, teks, status, dan warna berdasarkan role.
2. **Sentralisasi font:** AppTheme menyediakan font judul, font reguler, font kartu, dan font khusus untuk karakter dengan level tinggi.
3. **Sentralisasi border:** Pengaturan border komponen ditempatkan di AppTheme, termasuk border kartu berdasarkan role.
4. **Penerapan tema:** MainWindow menggunakan konstanta dan method AppTheme untuk pengaturan tampilan.
5. **Penyesuaian ukuran jendela:** Method pack() digunakan agar ukuran jendela mengikuti ukuran preferensi komponen.
6. **Penanda level tinggi:** HIGH_LEVEL_THRESHOLD digunakan sebagai konstanta batas level 5. Karakter dengan level minimal 5 ditampilkan menggunakan teks tebal dan warna emas.
7. **Properti tambahan:** Tooltip menampilkan nama, role, dan level karakter. Border dengan warna berbeda membantu membedakan role.

### Hasil Pengujian Remedial

| No. | Pengujian | Hasil |
|---|---|---|
| 1 | Kompilasi seluruh file Java TP10 menggunakan javac | Berhasil |
| 2 | Menjalankan aplikasi Character Manager | Berhasil |
| 3 | Menampilkan enam karakter pada aplikasi | Berhasil |
| 4 | Menampilkan warna kartu berdasarkan role | Berhasil |
| 5 | Menampilkan teks tebal dan emas untuk level minimal 5 | Berhasil |
| 6 | Menampilkan Tooltip saat kursor diarahkan ke kartu | Berhasil |
| 7 | Menampilkan border berbeda berdasarkan role | Berhasil |

Hasil pengujian menunjukkan bahwa implementasi theming dan properti komponen TP10 dapat dijalankan sesuai dengan perbaikan yang diperiksa.
