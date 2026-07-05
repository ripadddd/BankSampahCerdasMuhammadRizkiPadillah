package banksampah.model;

/*
 Muhammad Rizki Padillah - 2410010252
*/
public abstract class Sampah {

    // Seluruh atribut bersifat private -> Encapsulation
    private String kodeSampah;
    private String namaSampah;
    private double berat;              // dalam kilogram
    private double tingkatKelembaban;  // dalam persen (0 - 100)

    // Constructor
    public Sampah(String kodeSampah, String namaSampah, double berat, double tingkatKelembaban) {
        this.kodeSampah = kodeSampah;
        this.namaSampah = namaSampah;
        this.berat = berat;
        this.tingkatKelembaban = tingkatKelembaban;
    }

    // ===== Accessor (getter) =====
    public String getKodeSampah() {
        return kodeSampah;
    }

    public String getNamaSampah() {
        return namaSampah;
    }

    public double getBerat() {
        return berat;
    }

    public double getTingkatKelembaban() {
        return tingkatKelembaban;
    }

    // ===== Mutator (setter) dengan validasi sederhana =====
    public void setNamaSampah(String namaSampah) {
        this.namaSampah = namaSampah;
    }

    public void setBerat(double berat) {
        // Encapsulation: mencegah nilai berat yang tidak masuk akal
        this.berat = (berat > 0) ? berat : 0;
    }

    public void setTingkatKelembaban(double tingkatKelembaban) {
        if (tingkatKelembaban >= 0 && tingkatKelembaban <= 100) {
            this.tingkatKelembaban = tingkatKelembaban;
        }
    }

    /**
     * Setiap turunan Sampah WAJIB menentukan cara hitung poinnya
     * sendiri -> Polymorphism (method overriding).
     */
    public abstract double hitungPoin();

    /**
     * Setiap turunan Sampah WAJIB menentukan label kategorinya sendiri.
     */
    public abstract String getKategori();

    @Override
    public String toString() {
        return String.format("[%s] %-25s | Kategori: %-28s | Berat: %6.2f kg | Poin: %8.2f",
                kodeSampah, namaSampah, getKategori(), berat, hitungPoin());
    }
}
