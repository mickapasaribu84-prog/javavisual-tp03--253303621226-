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
- Eksperimen object reference dengan dua variabel yang menunjuk objek Character yang sama.
- Eksperimen shallow copy dengan menambahkan karakter ke salinan daftar.

**Bukti object reference:** Variabel asli dan duplikatReferensi menunjuk objek yang sama. Setelah level diubah melalui duplikatReferensi, level yang dibaca melalui asli berubah menjadi 99 dan perbandingan asli == duplikatReferensi menghasilkan true.

**Bukti shallow copy:** Penambahan karakter Hantu ke salinan daftar menghasilkan jumlah 3, sedangkan jumlah karakter dalam manager asli tetap 2.
- Pengujian daftar kosong.
- Pengujian fitur `renameCharacter()`.

#### Screenshot output sebelumnya

![Screenshot output sebelumnya](output_TP5.png)

#### Screenshot output setelah perbaikan

![Screenshot output setelah perbaikan](output_TP5_perbaikan.png)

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
