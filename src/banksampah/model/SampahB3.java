package banksampah.model;

/**
 * Sampah B3 (Bahan Berbahaya dan Beracun): baterai bekas, limbah
 * elektronik, oli bekas, limbah kimia rumah tangga, dsb.
 *
 * Karena butuh penanganan khusus, poin yang diberikan lebih rendah
 * dan akan dipotong biaya penanganan sesuai tingkat bahayanya.
 *
 * @author Muhammad Rizki Padillah - 2410010252
 */
public class SampahB3 extends Sampah {

    private int tingkatBahaya; // skala 1 (rendah) sampai 5 (sangat tinggi)

    public SampahB3(String kodeSampah, String namaSampah, double berat,
                     double tingkatKelembaban, int tingkatBahaya) {
        super(kodeSampah, namaSampah, berat, tingkatKelembaban);
        this.tingkatBahaya = tingkatBahaya;
    }

    public int getTingkatBahaya() {
        return tingkatBahaya;
    }

    public void setTingkatBahaya(int tingkatBahaya) {
        if (tingkatBahaya >= 1 && tingkatBahaya <= 5) {
            this.tingkatBahaya = tingkatBahaya;
        }
    }

    @Override
    public double hitungPoin() {
        double poinDasar = getBerat() * 300;
        double biayaPenanganan = tingkatBahaya * 50;
        double poinAkhir = poinDasar - biayaPenanganan;

        // Seleksi: poin tidak boleh negatif
        return (poinAkhir > 0) ? poinAkhir : 0;
    }

    @Override
    public String getKategori() {
        return "B3 (Tingkat Bahaya: " + tingkatBahaya + "/5)";
    }
}
