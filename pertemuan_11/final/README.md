# Sistem Manajemen & Kasir Klinik Kecantikan (Java OOP)

Sistem yang menggunakan bahasa pemrograman Java yang dirancang untuk alur pelayanan klinik kecantikan, mulai dari registrasi pasien, pengecekan jadwal therapist, pemilihan layanan perawatan, simulasi alur memori sistem, hingga mencetakan struk pembayaran.

---

## Struktur Proyek ( 14 File )

**1. Program Utama & Tampilan Menu**
* `klinikkecantikan.java` : Kelas utama (`main`) yang mengatur perulangan menu dan menghubungkan seluruh fitur.
* `MenuKlinik.java` : Menampilkan daftar menu utama dan katalog layanan *treatment*.

**2. Hierarki Data Orang ( Inheritance & Encapsulation )**
* `Person.java` : Kelas induk ( superclass ) untuk atribut dasar (`nama` dan `noTelepon`).
* `Therapist.java` : Kelas turunan dari `Person` untuk data pegawai, spesialisasi, dan status ketersediaan.
* `PasienKlinik.java` : Kelas turunan dari `Person` untuk menyimpan data transaksi pasien.

**3. Hierarki Layanan Perawatan (*Polymorphism*)**
* `Treatment.java` : Kelas induk ( superclass ) untuk atribut dan *method* dasar perawatan.
* `FacialTreatment.java` : Subkelas perawatan wajah ( atribut khusus: `jenisMasker` ).
* `LaserTreatment.java` : Subkelas perawatan laser ( atribut khusus: `tingkatEnergi` ).
* `InfusionTreatment.java` : Subkelas perawatan infus ( atribut khusus: `kandunganVitamin` ).
* `BodyScrubTreatment.java` : Subkelas perawatan lulur tubuh ( atribut khusus: `aromaScrub` ).

**4. Alur Fitur & Manajemen Sistem**
* `RegistrasiPasien.java` : Menangani input data pasien dan pemilihan therapist ( Menu 1 ).
* `ProsesSistem.java` : Simulasi urutan pemanggilan method dan pembersihan memori ( Menu 1 ).
* `LayananTreatment.java` : Menangani pemilihan jenis perawatan dan durasi jam ( Menu 2 ).
* `StrukPembayaran.java` : Menghitung total biaya dan mencetak nota transaksi ( Menu 4 ).

---

## Penerapan Konsep PBO (Pertemuan 2 – 10)

* **Pertemuan 2 & 3 ( Expression, Operator & Control Statement ) :** Penggunaan percabangan `if-else`, `switch-case`, perulangan `for` dan `do-while`, serta operator ternary untuk mengecek status ketersediaan therapist.
* **Pertemuan 4 ( Function & Parameter ):** Penerapan *method* `void` maupun return value ( `static` dan non-`static` ), serta pengiriman parameter primitif dan referensi objek ( `Scanner`, `PasienKlinik`, `Therapist[]` ) antar-file.
* **Pertemuan 5 ( Encapsulation ) :** Penerapan data hiding menggunakan access modifier `private` pada atribut inti, yang diakses secara terkontrol melalui constructor, getter, dan setter.
* **Pertemuan 7 ( Memory Management ):** Simulasi A Typical Calling Sequence pada `ProsesSistem.java` yang menggambarkan urutan antrean method di call stack hingga pembersihan memori via `return`.
* **Pertemuan 8 ( Inheritance ):** Penerapan Hierarchical Inheritance menggunakan kata kunci `extends` dan `super` dari kelas induk `Person` ke `Therapist` dan `PasienKlinik`.
* **Pertemuan 10 ( Polymorphism ):** Penerapan Runtime Polymorphism melalui method overriding ( `info()` dan `caraPerawatan()` ) serta upcasting objek subkelas ke tipe induk `Treatment` pada Menu 3.

---
## Struktur Folder

```text
pertemuan_11/
│
├── README.md
├── klinikkecantikan.java
├── MenuKlinik.java
├── Person.java
├── Therapist.java
├── PasienKlinik.java
├── Treatment.java
├── FacialTreatment.java
├── LaserTreatment.java
├── InfusionTreatment.java
├── BodyScrubTreatment.java
├── RegistrasiPasien.java
├── ProsesSistem.java
├── LayananTreatment.java
└── StrukPembayaran.java