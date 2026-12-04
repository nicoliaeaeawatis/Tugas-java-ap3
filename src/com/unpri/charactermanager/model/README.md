# TP14 – Character Manager v0.6
## Implementasi Form Input dan Validasi Data

### 1. Deskripsi Project

Pada TP14 ini, aplikasi Character Manager dikembangkan dengan menambahkan fitur form input karakter dan validasi data. Pengguna dapat menambahkan karakter melalui tampilan GUI menggunakan Java Swing.

Form input terdiri dari:
- **Nama Karakter:** menggunakan JTextField.
- **Role:** menggunakan JComboBox untuk memilih jenis karakter.
- **Level:** menggunakan JSpinner dengan rentang nilai 1–99.
- **Tombol Tambah Karakter:** untuk menyimpan karakter ke dalam daftar.

Validasi dilakukan agar data yang dimasukkan sesuai dengan ketentuan sebelum disimpan ke dalam CharacterManager.

### 2. Implementasi Validasi

Validasi dibagi menjadi dua bagian, yaitu:

**A. Validasi pada View**

Validasi pada CharacterFormPanel dilakukan untuk memeriksa input pengguna sebelum karakter dibuat. Beberapa pemeriksaan yang dilakukan:
- Nama karakter tidak boleh kosong.
- Nama karakter maksimal 20 karakter.
- Nama hanya boleh menggunakan huruf, angka, dan spasi.
- Nama karakter tidak boleh sama dengan karakter yang sudah ada.
- Nama tidak boleh menggunakan dua spasi secara berurutan.

Jika input tidak sesuai, aplikasi menampilkan pesan kesalahan pada form dan memberikan tanda berupa border berwarna merah.

**B. Validasi pada Model**

Validasi pada Character.java dilakukan untuk memastikan data karakter tetap benar meskipun dibuat dari bagian program lain, bukan hanya melalui form.

Aturan validasi model:
- Nama karakter tidak boleh kosong.
- Role tidak boleh bernilai null.
- Level harus berada pada rentang 1–99.
- Karakter dengan role MAGE memiliki level maksimal 60.
- Jumlah karakter yang dapat disimpan dibatasi maksimal 20 karakter melalui CharacterManager.

### 3. Pengujian Validasi

| No. | Input / Kondisi | Hasil yang Diharapkan | Lapisan |
|---|---|---|---|
| 1 | Nama kosong | Ditolak dan muncul pesan kesalahan | View |
| 2 | Nama lebih dari 20 karakter | Ditolak | View |
| 3 | Nama menggunakan simbol @ | Ditolak | View |
| 4 | Nama karakter sudah digunakan | Ditolak | View dan Model |
| 5 | Nama menggunakan dua spasi berurutan | Ditolak | View |
| 6 | Role MAGE dengan level 70 | Ditolak karena maksimal level MAGE adalah 60 | Model |
| 7 | Role WARRIOR dengan level 99 | Diterima | Model |
| 8 | Menambahkan karakter ke-21 | Ditolak karena batas maksimal 20 karakter | Model |

### 4. Dokumentasi Tampilan Program

**A. Validasi Nama Kosong**

Masukkan data tanpa mengisi nama karakter. Aplikasi akan menampilkan pesan bahwa nama karakter wajib diisi.

![Screenshot validasi nama kosong]![alt text](<WhatsApp Image 2026-12-04 at 15.39.28.jpeg>)

**B. Validasi Nama Duplikat**

Masukkan nama karakter yang sudah pernah ditambahkan. Aplikasi akan menolak data tersebut karena nama karakter sudah digunakan.

![Screenshot validasi nama duplikat]![alt text](<WhatsApp Image 2026-12-04 at 15.39.51.jpeg>)

**C. Berhasil Menambahkan Karakter**

Masukkan nama, role, dan level yang sesuai. Setelah tombol Tambah Karakter ditekan, karakter akan muncul pada daftar karakter di bagian bawah aplikasi.

![Screenshot karakter berhasil ditambahkan]![alt text](<WhatsApp Image 2026-12-04 at 15.39.51-1.jpeg>)

### 5. Integrasi dengan MainWindow

CharacterFormPanel diintegrasikan ke dalam MainWindow agar pengguna dapat menambahkan karakter langsung melalui aplikasi.

Setelah karakter berhasil ditambahkan, method refreshList() dipanggil untuk memperbarui daftar karakter. Method revalidate() dan repaint() digunakan agar perubahan tampilan langsung terlihat.

### 6. Catatan Implementasi

Pada versi ini masih terdapat beberapa kompromi sementara:
1. ActionListener digunakan secara langsung untuk menangani tombol tambah karakter agar proses input lebih sederhana.
2. CharacterFormPanel masih memanggil CharacterManager secara langsung untuk melakukan pengecekan nama dan menambahkan karakter.

Kedua hal tersebut masih dapat dikembangkan pada pertemuan berikutnya dengan pemisahan tanggung jawab yang lebih baik, misalnya menggunakan Controller agar pengelolaan event dan proses bisnis lebih terstruktur.

### 7. Kesimpulan

Melalui TP14 ini, aplikasi Character Manager memiliki fitur form input dan validasi data. Validasi dibagi menjadi View dan Model agar data yang disimpan tetap sesuai aturan. Selain itu, daftar karakter dapat diperbarui secara langsung setelah pengguna berhasil menambahkan karakter.

### 8. Dokumentasi Google Docs

Link pembahasan dan analisis AP18:

https://docs.google.com/document/d/1hIMmSSn4uo2n1PuRwLe7a4Gma9fSLlcUfHPRj8KDYeY/edit?usp=sharing

