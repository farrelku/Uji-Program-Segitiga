import java.util.Arrays;

/**
 * Program penentu jenis segitiga dari panjang tiga sisi.
 * Perbandingan panjang sisi pecahan memakai toleransi relatif 1%.
 */
public class Segitiga {

    private static final double TOLERANSI = 0.01;

    private Segitiga() {
    }

    /** Menerima masukan berupa teks; nilai yang tidak valid ditolak. */
    public static String tentukan(String a, String b, String c) {
        Double x = parse(a);
        Double y = parse(b);
        Double z = parse(c);
        if (x == null || y == null || z == null) {
            return "INPUT TIDAK VALID";
        }
        return tentukan(x, y, z);
    }

    /** Logika utama penentuan jenis segitiga. */
    public static String tentukan(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            return "BUKAN SEGITIGA";
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            return "BUKAN SEGITIGA";
        }
        if (sama(a, b) && sama(b, c)) {
            return "SEGITIGA SAMA SISI";
        }
        if (sama(a, b) || sama(a, c) || sama(b, c)) {
            return "SEGITIGA SAMA KAKI";
        }
        if (sikuSiku(a, b, c)) {
            return "SEGITIGA SIKU-SIKU";
        }
        return "SEGITIGA SEMBARANG";
    }

    /** Dua sisi dianggap sama bila selisihnya <= 1% nilai terbesarnya. */
    private static boolean sama(double p, double q) {
        double acuan = Math.max(Math.abs(p), Math.abs(q));
        return Math.abs(p - q) <= TOLERANSI * acuan;
    }

    /** Memeriksa teorema Pythagoras pada sisi terpanjang. */
    private static boolean sikuSiku(double a, double b, double c) {
        double[] sisi = {a, b, c};
        Arrays.sort(sisi);
        double miring = sisi[2] * sisi[2];
        double kaki = sisi[0] * sisi[0] + sisi[1] * sisi[1];
        return Math.abs(kaki - miring) <= TOLERANSI * miring;
    }

    /** Mengubah teks menjadi angka; null bila teks bukan angka. */
    private static Double parse(String nilai) {
        if (nilai == null || nilai.isBlank()) {
            return null;
        }
        try {
            return Double.parseDouble(nilai.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
