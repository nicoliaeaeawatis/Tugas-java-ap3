<<<<<<< HEAD
Character Manager — TP3 (Java Visual SIH-6406)

## Deskripsi

Character Manager adalah program Java sederhana untuk mengelola data karakter menggunakan konsep Object-Oriented Programming (OOP). Program ini menerapkan class, constructor, enum, encapsulation, serta fitur tambahan berupa mana dan pengecekan status hidup karakter.

## Screenshot Output

!![alt text](image.png)(output.png)
=======
# TP8 — Character Manager GUI dan Analisis MVC

## 1. Implementasi MainWindow

Pada TP8 ini, program Character Manager dikembangkan dari aplikasi berbasis console menjadi aplikasi berbasis GUI (*Graphical User Interface*) menggunakan Java Swing.

Class `MainWindow` menggunakan `JFrame` sebagai jendela utama aplikasi. Data karakter ditampilkan secara dinamis menggunakan perulangan (`for`), sehingga seluruh karakter yang tersimpan di dalam `CharacterManager` dapat ditampilkan secara otomatis tanpa harus menuliskan setiap karakter satu per satu.

Selain menampilkan daftar karakter, aplikasi juga dilengkapi dengan `JLabel` statistik yang menampilkan rata-rata level dari seluruh karakter. Nilai rata-rata tersebut dihitung berdasarkan data karakter yang dikelola oleh `CharacterManager`.

Dengan adanya pengembangan ini, pengguna dapat melihat informasi karakter melalui tampilan grafis yang lebih mudah dipahami dibandingkan dengan versi console.

## 2. Screenshot Hasil Program

Berikut merupakan dokumentasi hasil pengembangan aplikasi Character Manager pada TP8.

**Screenshot sebelum penambahan data:**

*(Masukkan gambar Screenshot 2026-10-23 165624.png di sini)*

**Screenshot setelah penambahan data:**
>>>>>>> sprint-4-layout

*(Masukkan gambar Screenshot 2026-10-23 165707.png di sini)*

<<<<<<< HEAD
```text
CharacterManager/
├── README.md
├── output.png
└── src/
    ├── Main.java
    └── com/
        └── unpri/
            └── charactermanager/
                └── model/
                    ├── Character.java
                    └── CharacterType.java
```

https://docs.google.com/document/d/1KItXMR23LWpFIc2pxm6GX3PtGBmMKYAsuRWfwW_jIm0/edit?usp=sharing
=======
Gambar hasil setelah penambahan data disimpan dengan nama `tp8-sesudah.png`.

## 3. Alur Data dan Konsep MVC

Alur kerja program dimulai dari class `Main` yang bertugas membuat objek karakter dan memasukkan data tersebut ke dalam `CharacterManager`.

Selanjutnya, objek `CharacterManager` diberikan kepada `MainWindow` melalui constructor. `MainWindow` kemudian mengambil seluruh data karakter dan menampilkannya menggunakan perulangan.

Dalam penerapan konsep MVC (*Model-View-Controller*) pada program ini:

- **Model:** `CharacterManager` berperan mengelola kumpulan data karakter, sedangkan `Character` menyimpan informasi setiap karakter.
- **View:** `MainWindow` berperan sebagai tampilan antarmuka yang menampilkan daftar karakter dan statistik rata-rata level kepada pengguna.
- **Controller:** Pada implementasi sederhana ini, class `Main` mengatur pembuatan data dan proses penghubungan antara Model dan View.

Dengan demikian, program telah menerapkan pemisahan tanggung jawab antara pengelolaan data dan tampilan aplikasi. Meskipun demikian, pada implementasi TP8 ini, `MainWindow` masih mengambil data secara langsung dari `CharacterManager`.

## 4. Karakter Baru

Pada pengembangan TP8, terdapat tiga karakter baru yang ditambahkan ke dalam program, yaitu:

| Nama | Tipe | Level | Keterangan |
|---|---|---|---|
| Necro | ASSASSIN | Default | Memiliki tipe karakter Assassin dengan mana sebesar 50. |
| Luna | MAGE | 5 | Karakter penyihir dengan level 5. |
| Boris | WARRIOR | 4 | Karakter petarung dengan level 4 dan HP 180. |

Selain ketiga karakter baru tersebut, program juga tetap menampilkan tiga karakter awal, yaitu Arthur, Merlin, dan Robin.

Dengan demikian, aplikasi menampilkan enam karakter yang terdiri dari tiga karakter awal dan tiga karakter tambahan.

## 5. Link Analisis GUI dan MVC

Dokumen analisis lengkap Bagian D dapat diakses melalui Google Docs berikut:

**[Dokumen Analisis GUI dan MVC – Bagian D](https://docs.google.com/document/d/1e4WSpcUuLrjbcymYySnkJd_caUBpeygr76uJX331IHs/edit?usp=sharing)**
>>>>>>> sprint-4-layout
