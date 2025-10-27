# Sistem Penilaian Akademik

Fitur utamanya adalah input nilai (Tugas, UTS, UAS) dan melihat transkrip nilai lengkap beserta IPK (GPA) mahasiswa.

## Cara Menjalankan

Jalankan script `run.sh` dari terminal:

```bash
./run.sh
```

Proyek ini dirancang untuk memenuhi semua 11 persyaratan teknis yang diberikan dalam tugas:

1. Bahasa Pemrograman : Java
2. Jenis Aplikasi: console-based (tanpa GUI). menggunakan `Scanner` untuk input menu interaktif.
3. Jumlah Class: Total 21 file .java
4. Implementasi 4 Relasi:

   - Inheritance: Menggunakan `abstract class Assessment` sebagai parent yang diwarisi oleh `Assignment`, `MidExam`, dan `FinalExam`.
   - Composition: `StudentGrade` terdiri dari objek `Assignment`, `MidExam`, dan `FinalExam`. Objek-objek nilai ini dibuat di dalam konstruktor `StudentGrade`, menunjukkan strong relationship.
   - Aggregation: `Major` memiliki sebuah List<Student>. Relasi ini adalah agregasi karena `Student` diterima dari luar (via repository) dan bisa ada secara independen dari `Major`.
   - Interface / Dependency: `GradingService` bergantung pada interface `IGradingStrategy`. Ini menerapkan Dependency Inversion Principle, di mana `GradingService` tidak bergantung pada implementasi konkrit (`StandardGradingStrategy`) tapi pada abstraksi.

5. Konsep OOP:

   - Encapsulation: Semua field di class model bersifat private dan diakses melalui public getter/setter.
   - Abstraction: Diterapkan melalui abstract class `Assessment` dan interface `IGradingStrategy`.
   - Polymorphism: Method overriding juga digunakan pada method `setScore` di semua turunan `Assessment`.

6. Exception Handling: Menggunakan `try-catch` di `GradingController` dan `StudentController` untuk menangani `Exception` (misal, `Student` atau `Course` tidak ditemukan saat runtime). `try-catch` juga dipakai di `StudentGrade` untuk menangani `IllegalArgumentException` saat validasi input nilai (misal, nilai < 0 atau > 100).

7. Struktur Data Koleksi: Menggunakan ArrayList di semua class Repository.

8. `AppController` berisi main loop (do-while) dan switch-case untuk navigasi menu aplikasi di konsol.

9. Penamaan: Mengikuti konvensi Java (PascalCase untuk class, camelCase untuk method dan variabel).

10. Komentar kode hanya untuk penjelasan penting, bukan catatan pembuatan.

11. Karya harus orisinal, dan setiap mahasiswa wajib dapat menjelaskan struktur kode yang dibuat
