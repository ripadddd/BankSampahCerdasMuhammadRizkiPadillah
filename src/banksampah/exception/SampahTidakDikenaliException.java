package banksampah.exception;

/**
 * Exception ini dilempar ketika "sensor" klasifikasi tidak dapat
 * mengenali jenis sampah berdasarkan indikator material yang diberikan.
 *
 * @author Muhammad Rizki Padillah - 2410010252
 */
public class SampahTidakDikenaliException extends Exception {

    public SampahTidakDikenaliException(String pesan) {
        super(pesan);
    }
}
