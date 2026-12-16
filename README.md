# Tugas 6 Kasus Uji Program Segitiga

## Anggota Kelompok

| No. | Nama Anggota             | NIM          |
| --- | ------------------------ | ------------ |
| 1   | Farrel Athallah          | 103072400136 |
| 2   | Salman Alfarizi          | 103072400047 |
| 3   | Sugiwindarto             | 103072400107 |
| 4   | Briliant Dahsyat Anugrah | 103072400164 |

## Soal

Buat seperangkat kasus uji (_black box testing_) untuk program yang menentukan
jenis segitiga dari tiga masukan berupa panjang sisi `a`, `b`, dan `c`.

Aturan keluaran program:

| Kondisi                                                | Keluaran             |
| ------------------------------------------------------ | -------------------- |
| Ada sisi `<= 0`                                        | `BUKAN SEGITIGA`     |
| `a + b <= c`, `a + c <= b`, atau `b + c <= a`          | `BUKAN SEGITIGA`     |
| `a = b = c`                                            | `SEGITIGA SAMA SISI` |
| Tepat dua sisi sama panjang                            | `SEGITIGA SAMA KAKI` |
| Kuadrat sisi terpanjang = jumlah kuadrat dua sisi lain | `SEGITIGA SIKU-SIKU` |
| Valid, tetapi tidak memenuhi kondisi di atas           | `SEGITIGA SEMBARANG` |
| Masukan bukan angka atau kurang dari tiga nilai        | `INPUT TIDAK VALID`  |

Perbandingan bilangan pecahan memakai toleransi relatif **1%**. Contoh:
`(2.99, 3.01, 3.00)` dianggap `SEGITIGA SAMA SISI`, sedangkan
`(2.90, 3.10, 3.00)` bukan.

Kasus uji harus mencakup kondisi normal, nilai batas (`a + b = c` dan
`a + b < c` pada tiga urutan sisi), sisi bernilai nol, sisi negatif, semua sisi
nol, masukan tidak valid, serta pecahan di dalam dan di luar toleransi.

## Isi Folder

| Berkas                   | Keterangan                                                                                                      |
| ------------------------ | --------------------------------------------------------------------------------------------------------------- |
| `Segitiga.java`          | Implementasi penentu jenis segitiga, termasuk penguraian masukan teks dan toleransi 1%                          |
| `JenisSegitigaTest.java` | Pengujian parameter JUnit 5 berisi 23 baris data (`@ParameterizedTest` + `@CsvSource`)                          |
| `CekKasusUji.java`       | Penjalan mandiri tanpa JUnit; mencetak status setiap kasus dan keluar dengan kode bukan nol bila ada yang gagal |

## Prasyarat

- JDK 17 atau lebih baru (diuji dengan OpenJDK 27.0.1.1)
- JUnit 5 (opsional, hanya untuk `JenisSegitigaTest`). Unduh
  `junit-platform-console-standalone` dari Maven Central.

## Cara Menjalankan

Semua perintah dijalankan dari dalam folder ini.

### Penjalan mandiri (tanpa JUnit)

```bash
javac Segitiga.java CekKasusUji.java
java CekKasusUji
```

### Pengujian JUnit 5

```bash
curl -LO https://repo1.maven.org/maven2/org/junit/platform/\
junit-platform-console-standalone/1.11.4/junit-platform-console-standalone-1.11.4.jar

javac -cp junit-platform-console-standalone-1.11.4.jar:. \
      Segitiga.java JenisSegitigaTest.java

java -jar junit-platform-console-standalone-1.11.4.jar execute \
     --class-path . --select-class JenisSegitigaTest --details=summary
```

## Hasil Pengujian

Seluruh 23 kasus uji lulus pada kedua penjalan.

```text
       23 tests found
      23 tests successful
        0 tests failed

23 dari 23 kasus uji lulus.
```
