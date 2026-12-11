# Jawaban Latihan Pertemuan 11: Exception Handling

**Mata Kuliah:** Object Oriented Programming (CSF308)  
**Topik:** Exception Handling dalam Java  

---

## Soal 1 — Tebak Output (`try`, `catch`, `finally`)

**Output Console :**

```text
A
C
D
E
```

**Penjelasan :**
Baris `"B"` ga ikut tercetak, karna array angka hanya punya 3 elemen di index `0`, `1`, dan `2`. Pas program coba akses `angka[3]`, langsung muncul error `ArrayIndexOutOfBoundsException`. Karena error, eksekusi di blok `try` otomatis berhenti dan langsung ke blok `catch` ( mencetak `"C"` ). Setelah itu, blok `finally` tetap dijalanin ( mencetak `"D"` ), lalu program lanjut mengeksekusi baris terakhir di luar blok ( mencetak `"E"` ).aris `"B"` ga ikut terceta, karna array angka hanya punya 3 elemen di index `0`, `1`, dan `2`. Pas program coba akses `angka[3]`, langsung muncul error `ArrayIndexOutOfBoundsException`. Karena error, eksekusi di blok `try` otomatis berhenti dan langsung ke blok `catch` ( mencetak `"C"` ). Setelah itu, blok `finally` tetap dijalanin ( mencetak `"D"` ), lalu program lanjut mengeksekusi baris terakhir di luar blok ( mencetak `"E"` )

## Soal 2 — Identifikasi Jenis Exception

1. **`ArithmeticException`** : muncul karna ada pembagian bilangan bulat dengan angka nol ( `15 / 0` ).
2. **`NullPointerException`** : muncul karna program mencoba memanggil method `.length()` pada variabel `nama` yang isinya masih `null`.
3. **`NumberFormatException`** : muncul karna teks `"sepuluh"` gagal dan diubah jadi tipe data angka (`int`).
4. **`ArrayIndexOutOfBoundsException`** : muncul karna array `data` cuma punya 2 elemen ( index `0` dan `1` ), tapi program coba akses `data[5]`.