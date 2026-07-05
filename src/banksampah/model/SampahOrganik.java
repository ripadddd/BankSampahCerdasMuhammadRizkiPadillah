package banksampah.model;

/**
 * Sampah organik: sisa makanan, daun, kulit buah, dsb.
 * Nilai poinnya dipengaruhi oleh tingkat kelembaban -- semakin basah,
 * semakin berat kandungan airnya sehingga nilai poin sedikit dikurangi.
 * 
   Muhammad Rizki Padillah - 2410010252
 */
public class SampahOrganik extends Sampah {

    private static final double TARIF_PER_KG = 500; // poin per kilogram
    private String jenisOlahan; // contoh: Kompos, Biogas, Pakan Ternak

    public SampahOrganik(String kodeSampah, String namaSampah, double berat,
                          double tingkatKelembaban, String jenisOlahan) {
        super(kodeSampah, namaSampah, berat, tingkatKelembaban);
        this.jenisOlahan = jenisOlahan;
    }

    public String getJenisOlahan() {
        return jenisOlahan;
    }

    public void setJenisOlahan(String jenisOlahan) {
        this.jenisOlahan = jenisOlahan;
    }

    @Override
    public double hitungPoin() {
        double poin = getBerat() * TARIF_PER_KG;
        if (getTingkatKelembaban() > 70) {
            poin *= 0.8;
        }
        return poin;
    }

    @Override
    public String getKategori() {
        return "Organik (" + jenisOlahan + ")";
    }
}
