/**
 * Penjalan kasus uji Tabel 3.1 tanpa JUnit.
 * Kompilasi: javac Segitiga.java CekKasusUji.java
 * Jalankan : java CekKasusUji
 */
public class CekKasusUji {

    public static void main(String[] args) {
        String[][] kasus = {
            {"3", "4", "5", "SEGITIGA SIKU-SIKU"},
            {"4", "3", "5", "SEGITIGA SIKU-SIKU"},
            {"5", "4", "3", "SEGITIGA SIKU-SIKU"},
            {"5", "6", "7", "SEGITIGA SEMBARANG"},
            {"6", "6", "6", "SEGITIGA SAMA SISI"},
            {"5", "5", "8", "SEGITIGA SAMA KAKI"},
            {"5", "8", "5", "SEGITIGA SAMA KAKI"},
            {"8", "5", "5", "SEGITIGA SAMA KAKI"},
            {"2.99", "3.01", "3.00", "SEGITIGA SAMA SISI"},
            {"2.90", "3.10", "3.00", "SEGITIGA SEMBARANG"},
            {"3", "4", "6.99", "SEGITIGA SEMBARANG"},
            {"3", "4", "7", "BUKAN SEGITIGA"},
            {"3", "7", "4", "BUKAN SEGITIGA"},
            {"7", "3", "4", "BUKAN SEGITIGA"},
            {"3", "4", "7.01", "BUKAN SEGITIGA"},
            {"3", "7.01", "4", "BUKAN SEGITIGA"},
            {"7.01", "3", "4", "BUKAN SEGITIGA"},
            {"0", "5", "5", "BUKAN SEGITIGA"},
            {"5", "0", "5", "BUKAN SEGITIGA"},
            {"-1", "4", "5", "BUKAN SEGITIGA"},
            {"0", "0", "0", "BUKAN SEGITIGA"},
            {"bukan angka", "4", "5", "INPUT TIDAK VALID"},
            {"3", "4", null, "INPUT TIDAK VALID"},
        };

        int lulus = 0;
        System.out.printf("%-4s %-13s %-13s %-6s %-20s %s%n",
                "No", "a", "b", "c", "Hasil", "Status");

        for (int i = 0; i < kasus.length; i++) {
            String[] k = kasus[i];
            String hasil = Segitiga.tentukan(k[0], k[1], k[2]);
            boolean benar = hasil.equals(k[3]);
            if (benar) {
                lulus++;
            }
            System.out.printf("%-4d %-13s %-13s %-6s %-20s %s%n",
                    i + 1, k[0], k[1], k[2] == null ? "(kosong)" : k[2],
                    hasil, benar ? "LULUS" : "GAGAL");
        }

        System.out.printf("%n%d dari %d kasus uji lulus.%n",
                lulus, kasus.length);
        if (lulus != kasus.length) {
            System.exit(1);
        }
    }
}
