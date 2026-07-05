package banksampah.util;

import banksampah.exception.SampahTidakDikenaliException;
import banksampah.model.Sampah;
import banksampah.model.SampahAnorganik;
import banksampah.model.SampahB3;
import banksampah.model.SampahOrganik;

/*
  Muhammad Rizki Padillah - 2410010252
 */
public class SensorKlasifikasi {

    public static Sampah klasifikasikan(String kode, String nama, double berat,
                                         double kelembaban, String indikatorMaterial)
            throws SampahTidakDikenaliException {

        if (indikatorMaterial == null || indikatorMaterial.trim().isEmpty()) {
            throw new SampahTidakDikenaliException("Indikator material tidak boleh kosong!");
        }

        String indikator = indikatorMaterial.trim().toLowerCase();

        // Aturan 1: indikator B3 selalu diprioritaskan karena paling berbahaya
        if (indikator.contains("baterai") || indikator.contains("elektronik")
                || indikator.contains("kimia") || indikator.contains("oli")
                || indikator.contains("lampu")) {
            int tingkatBahaya = tentukanTingkatBahaya(indikator);
            return new SampahB3(kode, nama, berat, kelembaban, tingkatBahaya);
        }

        // Aturan 2: kelembaban tinggi atau indikator sisa makanan -> organik
        if (indikator.contains("sisa makanan") || indikator.contains("daun")
                || indikator.contains("kulit buah") || indikator.contains("sayur")
                || kelembaban >= 60) {
            String jenisOlahan = (kelembaban >= 80) ? "Biogas" : "Kompos";
            return new SampahOrganik(kode, nama, berat, kelembaban, jenisOlahan);
        }

        // Aturan 3: sisanya diklasifikasikan sebagai anorganik berdasar material
        if (indikator.contains("botol") || indikator.contains("plastik")) {
            return new SampahAnorganik(kode, nama, berat, kelembaban, "Plastik");
        } else if (indikator.contains("kardus") || indikator.contains("kertas")
                || indikator.contains("koran")) {
            return new SampahAnorganik(kode, nama, berat, kelembaban, "Kertas");
        } else if (indikator.contains("kaleng") || indikator.contains("besi")
                || indikator.contains("logam") || indikator.contains("aluminium")) {
            return new SampahAnorganik(kode, nama, berat, kelembaban, "Logam");
        } else if (indikator.contains("kaca") || indikator.contains("beling")) {
            return new SampahAnorganik(kode, nama, berat, kelembaban, "Kaca");
        }

        // Tidak ada aturan yang cocok -> sensor tidak mengenali sampahnya
        throw new SampahTidakDikenaliException(
                "Sensor tidak dapat mengenali jenis sampah dari indikator: '" + indikatorMaterial + "'");
    }

    private static int tentukanTingkatBahaya(String indikator) {
        if (indikator.contains("kimia")) {
            return 5;
        } else if (indikator.contains("baterai")) {
            return 4;
        } else if (indikator.contains("elektronik")) {
            return 3;
        } else {
            return 2;
        }
    }
}
