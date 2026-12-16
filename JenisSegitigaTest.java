import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Pengujian parameter untuk seluruh kasus uji pada Tabel 3.1.
 * Dijalankan dengan JUnit 5.
 */
class JenisSegitigaTest {

    @ParameterizedTest(name = "[{index}] ({0}, {1}, {2}) -> {3}")
    @CsvSource(delimiter = '|', value = {
        // Normal
        "3    | 4    | 5    | SEGITIGA SIKU-SIKU",
        "4    | 3    | 5    | SEGITIGA SIKU-SIKU",
        "5    | 4    | 3    | SEGITIGA SIKU-SIKU",
        "5    | 6    | 7    | SEGITIGA SEMBARANG",
        "6    | 6    | 6    | SEGITIGA SAMA SISI",
        "5    | 5    | 8    | SEGITIGA SAMA KAKI",
        "5    | 8    | 5    | SEGITIGA SAMA KAKI",
        "8    | 5    | 5    | SEGITIGA SAMA KAKI",
        "2.99 | 3.01 | 3.00 | SEGITIGA SAMA SISI",
        "2.90 | 3.10 | 3.00 | SEGITIGA SEMBARANG",
        // Batas
        "3    | 4    | 6.99 | SEGITIGA SEMBARANG",
        "3    | 4    | 7    | BUKAN SEGITIGA",
        "3    | 7    | 4    | BUKAN SEGITIGA",
        "7    | 3    | 4    | BUKAN SEGITIGA",
        "3    | 4    | 7.01 | BUKAN SEGITIGA",
        "3    | 7.01 | 4    | BUKAN SEGITIGA",
        "7.01 | 3    | 4    | BUKAN SEGITIGA",
        // Invalid
        "0    | 5    | 5    | BUKAN SEGITIGA",
        "5    | 0    | 5    | BUKAN SEGITIGA",
        "-1   | 4    | 5    | BUKAN SEGITIGA",
        "0    | 0    | 0    | BUKAN SEGITIGA",
        "bukan angka | 4 | 5 | INPUT TIDAK VALID",
        "3    | 4    |      | INPUT TIDAK VALID",
    })
    void menentukanJenisSegitiga(String a, String b, String c,
                                 String harapan) {
        assertEquals(harapan, Segitiga.tentukan(a, b, c));
    }
}
