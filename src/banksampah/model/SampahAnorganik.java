package banksampah.model;

/**
 * Sampah anorganik: plastik, kertas, logam, kaca, dsb.
 * Tarif poin berbeda-beda tergantung jenis materialnya.
 * 
  Muhammad Rizki Padillah - 2410010252
 */
public class SampahAnorganik extends Sampah {

    private String jenisMaterial; // Plastik, Kertas, Logam, Kaca, dll

    public SampahAnorganik(String kodeSampah, String namaSampah, double berat,
                            double tingkatKelembaban, String jenisMaterial) {
        super(kodeSampah, namaSampah, berat, tingkatKelembaban);
        this.jenisMaterial = jenisMaterial;
    }

    public String getJenisMaterial() {
        return jenisMaterial;
    }

    public void setJenisMaterial(String jenisMaterial) {
        this.jenisMaterial = jenisMaterial;
    }

    @Override
    public double hitungPoin() {
        double tarifPerKg;

        // Seleksi (switch) menentukan tarif berdasarkan jenis material
        switch (jenisMaterial.toLowerCase()) {
            case "plastik":
                tarifPerKg = 2000;
                break;
            case "kertas":
                tarifPerKg = 1500;
                break;
            case "logam":
                tarifPerKg = 4500;
                break;
            case "kaca":
                tarifPerKg = 1000;
                break;
            default:
                tarifPerKg = 800;
        }

        return getBerat() * tarifPerKg;
    }

    @Override
    public String getKategori() {
        return "Anorganik - " + jenisMaterial;
    }
}
